package com.example.provaapiIsabeliFerreira.service;

import com.example.provaapiIsabeliFerreira.dto.ProdutoRequestDto;
import com.example.provaapiIsabeliFerreira.dto.ProdutoResponseDto;
import com.example.provaapiIsabeliFerreira.dto.categoria.CategoriaRequestDto;
import com.example.provaapiIsabeliFerreira.dto.categoria.CategoriaResponseDto;
import com.example.provaapiIsabeliFerreira.exception.CategoriaNaoExisteException;
import com.example.provaapiIsabeliFerreira.exception.ProdutoNaoExisteException;
import com.example.provaapiIsabeliFerreira.mapper.CategoriaMapper;
import com.example.provaapiIsabeliFerreira.mapper.ProdutoMapper;
import com.example.provaapiIsabeliFerreira.model.Categoria;
import com.example.provaapiIsabeliFerreira.model.Produto;
import com.example.provaapiIsabeliFerreira.repository.CategoriaRepository;
import com.example.provaapiIsabeliFerreira.repository.ProdutoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor

public class ProdutoService {
    private final ProdutoRepository produtoRepository;
    private final ProdutoMapper produtoMapper;
    private final CategoriaRepository categoriaRepository;

    public ProdutoResponseDto criarProduto(ProdutoRequestDto requestDto) {

        Categoria categoria = categoriaRepository.findById(requestDto.idCategoria())
                .orElseThrow(()-> new CategoriaNaoExisteException());

        Produto produto = produtoMapper.toEntity(requestDto);
        produto.setCategoria(categoria);
        return produtoMapper.toResponseDto(produtoRepository.save(produto));
    }

    public List<ProdutoResponseDto> listarTodosProdutos() {
        return produtoRepository.findAll()
                .stream()
                .map(produtoMapper:: toResponseDto)
                .toList();
    }


    public ProdutoResponseDto buscarProdutoPorId(Long id) {
        return  produtoMapper.toResponseDto(
                produtoRepository.findById(id).orElseThrow(ProdutoNaoExisteException::new));
    }

    public ProdutoResponseDto atualizarProduto(Long id, ProdutoRequestDto requestDto) {
       Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new CategoriaNaoExisteException());

        produto = produtoMapper.toUpdate(produto,requestDto);
         if(requestDto.idCategoria()!= produto.getId()){
            Categoria categoria = categoriaRepository.findById(requestDto.idCategoria())
                    .orElseThrow(() -> new CategoriaNaoExisteException());


             produto.setCategoria(categoria);
    }
        return produtoMapper.toResponseDto(produtoRepository.save(produto));



    }

}