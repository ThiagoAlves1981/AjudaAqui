package com.AjudaAqui.trabalhoFinalDAW.service;



import com.AjudaAqui.trabalhoFinalDAW.projeto.DTO.ItemPedidoRelatorioDTO;
import com.AjudaAqui.trabalhoFinalDAW.projeto.DTO.PedidoRelatorioDTO;
import com.AjudaAqui.trabalhoFinalDAW.model.Item;
import com.AjudaAqui.trabalhoFinalDAW.model.Pedido;
import com.AjudaAqui.trabalhoFinalDAW.repository.PedidoRepository;
import net.sf.jasperreports.engine.JRParameter;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

@Service
public class RelatorioPedidoService {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final PedidoRepository pedidoRepository;

    public RelatorioPedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @Transactional(readOnly = true)
    public byte[] gerarRelatorioPedidosPdf(String status) {
        List<Pedido> pedidos = buscarPedidos(status);

        List<PedidoRelatorioDTO> dados = pedidos.stream()
                .map(this::converterParaDTO)
                .toList();

        try (InputStream masterStream = new ClassPathResource("reports/relatorio_pedidos.jrxml").getInputStream();
             InputStream subStream = new ClassPathResource("reports/subreport_itens.jrxml").getInputStream()) {

            JasperReport relatorioPrincipal = JasperCompileManager.compileReport(masterStream);
            JasperReport subrelatorioItens = JasperCompileManager.compileReport(subStream);

            Map<String, Object> parametros = new HashMap<>();
            parametros.put("SUBREPORT_ITENS", subrelatorioItens);
            parametros.put("DATA_GERACAO", LocalDateTime.now().format(FORMATTER));
            parametros.put("FILTRO_DESCRICAO",
                    (status != null && !status.isBlank())
                            ? "Filtro aplicado — Status: " + status
                            : "Todos os pedidos cadastrados");
            parametros.put(JRParameter.REPORT_LOCALE, Locale.forLanguageTag("pt-BR"));

            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(dados);
            JasperPrint jasperPrint = JasperFillManager.fillReport(relatorioPrincipal, parametros, dataSource);

            return JasperExportManager.exportReportToPdf(jasperPrint);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao gerar relatório de pedidos em PDF", e);
        }
    }

    private List<Pedido> buscarPedidos(String status) {
        List<Pedido> todos = pedidoRepository.findAll();
        if (status == null || status.isBlank()) {
            return todos;
        }
        return todos.stream()
                .filter(p -> p.getStatusPedido() != null
                        && p.getStatusPedido().toString().equalsIgnoreCase(status))
                .toList();
    }

    private PedidoRelatorioDTO converterParaDTO(Pedido pedido) {
        List<ItemPedidoRelatorioDTO> itensDTO = Optional.ofNullable(pedido.getListaItensPedido())
                .orElse(Collections.emptyList())
                .stream()
                .map(this::converterItemParaDTO)
                .toList();

        String nomeCliente = (pedido.getClienteComprador() != null && pedido.getClienteComprador().getNome() != null)
                ? pedido.getClienteComprador().getNome()
                : "Não informado";

        String dataFormatada = (pedido.getDataHoraPedido() != null)
                ? pedido.getDataHoraPedido().format(FORMATTER)
                : "-";

        String statusTexto = (pedido.getStatusPedido() != null)
                ? pedido.getStatusPedido().toString()
                : "-";

        BigDecimal total = itensDTO.stream()
                .map(ItemPedidoRelatorioDTO::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new PedidoRelatorioDTO(
                pedido.getId(),
                nomeCliente,
                dataFormatada,
                statusTexto,
                total,
                itensDTO
        );
    }

    private ItemPedidoRelatorioDTO converterItemParaDTO(Item item) {
        String nomeProduto = (item.getProduto() != null && item.getProduto().getNome() != null)
                ? item.getProduto().getNome()
                : "Produto sem nome";

        Integer qtd = Optional.ofNullable(item.getQuantidade()).orElse(0);
        BigDecimal preco = Optional.ofNullable(item.getPrecoUnitario()).orElse(BigDecimal.ZERO);
        BigDecimal subtotal = preco.multiply(BigDecimal.valueOf(qtd));

        return new ItemPedidoRelatorioDTO(nomeProduto, qtd, preco, subtotal);
    }
}
