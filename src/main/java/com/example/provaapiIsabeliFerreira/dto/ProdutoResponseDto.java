package com.example.provaapiIsabeliFerreira.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ProdutoResponseDto (

        Long id,
        String nome,
        String descricao,
        BigDecimal preco,
        LocalDate dataCadastro,
        //faltou na prova

        Long idCategoria
){
}
