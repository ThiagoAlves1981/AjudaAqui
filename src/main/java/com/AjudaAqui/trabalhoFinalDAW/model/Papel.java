package com.AjudaAqui.trabalhoFinalDAW.model;

public enum Papel {
    ADMIN("Administrador"),
    OPERADOR("Operador");

    private final String descricao;

    Papel(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}