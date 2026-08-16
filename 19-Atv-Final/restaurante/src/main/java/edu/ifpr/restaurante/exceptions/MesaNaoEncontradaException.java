package edu.ifpr.restaurante.exceptions;

public class MesaNaoEncontradaException extends RuntimeException {
    public MesaNaoEncontradaException(String msg){
        super(msg);
    }
}
