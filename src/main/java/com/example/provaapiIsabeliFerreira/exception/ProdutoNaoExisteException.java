package com.example.provaapiIsabeliFerreira.exception;

public class ProdutoNaoExisteException extends  RuntimeException{
     public ProdutoNaoExisteException(){
          super("Produto não encontrado!");
     }
}
