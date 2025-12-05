package com.example.provaapiIsabeliFerreira.mapper;

import com.example.provaapiIsabeliFerreira.dto.categoria.CategoriaRequestDto;
import com.example.provaapiIsabeliFerreira.dto.categoria.CategoriaResponseDto;
import com.example.provaapiIsabeliFerreira.dto.ProdutoCategoriaDto;
import com.example.provaapiIsabeliFerreira.model.Categoria;
import org.springframework.stereotype.Component;

@Component
public class CategoriaMapper {


 public Categoria toEntity(CategoriaRequestDto requestDto){
        return new Categoria(
                requestDto.nome()


        );
    }

    public CategoriaResponseDto toResponseDto(Categoria categoria){
        return new CategoriaResponseDto(
                categoria.getId(),
                categoria.getNome()
        );
    }


    public Categoria toUpdate(Categoria categoria, CategoriaRequestDto requestDto) {

     categoria.setNome((requestDto.nome()));

     return categoria;
    }


}

