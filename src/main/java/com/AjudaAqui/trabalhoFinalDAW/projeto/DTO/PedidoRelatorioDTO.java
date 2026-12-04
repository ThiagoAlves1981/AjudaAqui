package com.AjudaAqui.trabalhoFinalDAW.projeto.DTO;

import java.math.BigDecimal;
import java.util.List;

public class PedidoRelatorioDTO {

    private Long id;
    private String nomeCliente;
    private String dataPedido;
    private String status;
    private BigDecimal valorTotal;
    private List<ItemPedidoRelatorioDTO> itens;

    public PedidoRelatorioDTO(Long id, String nomeCliente, String dataPedido,
                              String status, BigDecimal valorTotal,
                              List<ItemPedidoRelatorioDTO> itens) {
        this.id = id;
        this.nomeCliente = nomeCliente;
        this.dataPedido = dataPedido;
        this.status = status;
        this.valorTotal = valorTotal;
        this.itens = itens;
    }

    public Long getId() { return id; }
    public String getNomeCliente() { return nomeCliente; }
    public String getDataPedido() { return dataPedido; }
    public String getStatus() { return status; }
    public BigDecimal getValorTotal() { return valorTotal; }
    public List<ItemPedidoRelatorioDTO> getItens() { return itens; }
}

