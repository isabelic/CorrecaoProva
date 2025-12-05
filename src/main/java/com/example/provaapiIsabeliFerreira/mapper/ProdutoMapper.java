package com.example.provaapiIsabeliFerreira.mapper;

import com.example.provaapiIsabeliFerreira.dto.*;
import com.example.provaapiIsabeliFerreira.model.Categoria;
import com.example.provaapiIsabeliFerreira.model.Produto;
import org.springframework.stereotype.Component;

@Component
public class ProdutoMapper {
    public Produto toEntity(ProdutoRequestDto requestDto){
        return new Produto(
                requestDto.nome(),
                requestDto.descricao(),
                requestDto.preco(),
                requestDto.dataCadastro()
        );
    }

    public ProdutoResponseDto toResponseDto(Produto produto){
        return new ProdutoResponseDto(
                produto.getId(),
                produto.getNomeProduto(),
                produto.getDescricao(),
                produto.getPreco(),
                produto.getDataCadastro(),
                produto.getCategoria().getId()
        );
    }

    public ProdutoCategoriaDto toProdutoCategoriaResponseDto(String nomeProduto, String nomeCategoria){
        return new ProdutoCategoriaDto(
                nomeProduto,
                nomeCategoria
        );
    }

    public Produto toUpdate(Produto produto, ProdutoRequestDto requestDto) {
        produto.setNomeProduto(requestDto.nome());
        produto.setDescricao(requestDto.descricao());
        produto.setPreco(requestDto.preco());
        produto.setDataCadastro(requestDto.dataCadastro());
       return  produto;
    }
}
