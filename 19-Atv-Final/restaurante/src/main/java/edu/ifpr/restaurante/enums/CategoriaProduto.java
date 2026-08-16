package edu.ifpr.restaurante.enums;

public enum CategoriaProduto {

    ENTRADA("Entrada"),
    PRATO_PRINCIPAL("Prato Principal"),
    SOBREMESA("Sobremesa"),
    BEBIDA("Bebida"),
    LANCHE("Lanche"),
    PORCAO("Porção");

    private final String descricao;

    CategoriaProduto(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
