package edu.ifpr.restaurante.enums;

public enum StatusPedido {
    
    ABERTO("Aberto"),
    PREPARANDO("Preparando"),
    FINALIZADO("Finalizado"),
    CANCELADO("Cancelado");

    private final String descricao;

    StatusPedido(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
