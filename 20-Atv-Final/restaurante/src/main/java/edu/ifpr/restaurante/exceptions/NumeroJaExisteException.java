package edu.ifpr.restaurante.exceptions;

public class NumeroJaExisteException extends RuntimeException{
    public NumeroJaExisteException(Integer numMesa){
        super("O numero: " + numMesa + " ja existe");
    }
}
