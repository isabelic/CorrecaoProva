package com.example.provaapiIsabeliFerreira.controller;

import com.example.provaapiIsabeliFerreira.dto.categoria.CategoriaRequestDto;
import com.example.provaapiIsabeliFerreira.dto.categoria.CategoriaResponseDto;
import com.example.provaapiIsabeliFerreira.service.CategoriaService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
@AllArgsConstructor
public class CategoriaController {


        private final CategoriaService categoriaService;

    @PostMapping
    public ResponseEntity<CategoriaResponseDto> criarCategoria(@RequestBody CategoriaRequestDto requestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaService.criarCategoria(requestDto));
    }

    @GetMapping
    public ResponseEntity<List<CategoriaResponseDto>> listarTodasCategorias(){
        return ResponseEntity.status(HttpStatus.OK).body(categoriaService.listarTodasCategorias());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaResponseDto> buscarCategoriaPorId(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(categoriaService.buscarCategoriaPorId(id));
    }

   @PutMapping("/{id}")
    public ResponseEntity<CategoriaResponseDto> atualizarCategoria(
            @PathVariable Long id,
            @RequestBody CategoriaRequestDto requestDto
            ){
        return ResponseEntity.status(HttpStatus.OK).body(categoriaService.atualizarCategoria(id,requestDto));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCategoria(
            @PathVariable Long id
    ){
        categoriaService.deletarCategoria(id);

    return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
}



}

