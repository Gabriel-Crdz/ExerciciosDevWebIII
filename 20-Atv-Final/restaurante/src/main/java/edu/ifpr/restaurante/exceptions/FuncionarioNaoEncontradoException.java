package edu.ifpr.restaurante.exceptions;

public class FuncionarioNaoEncontradoException extends RuntimeException{
    
    public FuncionarioNaoEncontradoException(String msg){
        super(msg);
    }
}
