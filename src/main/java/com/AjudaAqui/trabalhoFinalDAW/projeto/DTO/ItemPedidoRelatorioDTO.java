package com.AjudaAqui.trabalhoFinalDAW.projeto.DTO;

import java.math.BigDecimal;

public class ItemPedidoRelatorioDTO {

    private String nomeProduto;
    private Integer quantidade;
    private BigDecimal precoUnitario;
    private BigDecimal subtotal;

    public ItemPedidoRelatorioDTO(String nomeProduto, Integer quantidade,
                                  BigDecimal precoUnitario, BigDecimal subtotal) {
        this.nomeProduto = nomeProduto;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
        this.subtotal = subtotal;
    }

    public String getNomeProduto() { return nomeProduto; }
    public Integer getQuantidade() { return quantidade; }
    public BigDecimal getPrecoUnitario() { return precoUnitario; }
    public BigDecimal getSubtotal() { return subtotal; }
}