package edu.ifpr.restaurante.exceptions;

public class NumeroNegativoException extends RuntimeException {
    public NumeroNegativoException(String msg){
        super(msg);
    }
}
