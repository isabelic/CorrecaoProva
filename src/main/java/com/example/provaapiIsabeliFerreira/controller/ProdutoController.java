package com.example.provaapiIsabeliFerreira.controller;

import com.example.provaapiIsabeliFerreira.dto.ProdutoRequestDto;
import com.example.provaapiIsabeliFerreira.dto.ProdutoResponseDto;
import com.example.provaapiIsabeliFerreira.dto.categoria.CategoriaRequestDto;
import com.example.provaapiIsabeliFerreira.dto.categoria.CategoriaResponseDto;
import com.example.provaapiIsabeliFerreira.model.Produto;
import com.example.provaapiIsabeliFerreira.service.CategoriaService;
import com.example.provaapiIsabeliFerreira.service.ProdutoService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
@AllArgsConstructor
public class ProdutoController {

    private final ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<ProdutoResponseDto> criarProduto(@RequestBody ProdutoRequestDto requestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(produtoService.criarProduto(requestDto));
    }

    @GetMapping
    public ResponseEntity<List<ProdutoResponseDto>> listarTodosProdutos(){
        return ResponseEntity.status(HttpStatus.OK).body(produtoService.listarTodosProdutos());
    }


    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponseDto> buscarProdutoPorId(
            @PathVariable Long id
    ){
        return ResponseEntity.status(HttpStatus.OK).body(produtoService.buscarProdutoPorId(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<ProdutoResponseDto> atualizarProduto(
            @PathVariable Long id,
            @RequestBody ProdutoRequestDto requestDto
    ){
        return ResponseEntity.status(HttpStatus.OK).body(produtoService.atualizarProduto(id,requestDto));
    }


}
