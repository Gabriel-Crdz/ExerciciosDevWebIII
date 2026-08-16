package edu.ifpr.restaurante.exceptions;

public class ProdutoNaoEncontradoException extends RuntimeException{
    
    public ProdutoNaoEncontradoException(String msg){
        super(msg);
    }
}
