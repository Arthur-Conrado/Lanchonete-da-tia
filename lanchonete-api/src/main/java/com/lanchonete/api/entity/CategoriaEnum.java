package com.lanchonete.api.entity;

public enum CategoriaEnum {
    BEBIDA("Bebida"),
    SALGADO("Salgado"),
    DOCE("Doce");

    private final String descricao;

    CategoriaEnum(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
