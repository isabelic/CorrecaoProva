package com.example.provaapiIsabeliFerreira.exception;

public class CategoriaNaoExisteException extends RuntimeException{
    public CategoriaNaoExisteException(){
        super("Categoria não encontrada!");
    }
}
