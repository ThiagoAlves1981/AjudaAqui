package com.AjudaAqui.trabalhoFinalDAW.controller;



import com.AjudaAqui.trabalhoFinalDAW.service.RelatorioPedidoService;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/relatorios")
public class RelatorioPedidoController {

    private final RelatorioPedidoService relatorioPedidoService;

    public RelatorioPedidoController(RelatorioPedidoService relatorioPedidoService) {
        this.relatorioPedidoService = relatorioPedidoService;
    }

    @GetMapping("/pedidos/pdf")
    public ResponseEntity<byte[]> gerarRelatorioPedidos(
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "false") boolean download) {

        byte[] pdf = relatorioPedidoService.gerarRelatorioPedidosPdf(status);

        ContentDisposition disposition = download
                ? ContentDisposition.attachment().filename("relatorio-pedidos.pdf").build()
                : ContentDisposition.inline().filename("relatorio-pedidos.pdf").build();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDisposition(disposition);

        return ResponseEntity.ok()
                .headers(headers)
                .body(pdf);
    }
}
