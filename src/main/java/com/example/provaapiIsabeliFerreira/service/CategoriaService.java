package com.example.provaapiIsabeliFerreira.service;

import ch.qos.logback.core.util.DefaultInvocationGate;
import com.example.provaapiIsabeliFerreira.dto.ProdutoResponseDto;
import com.example.provaapiIsabeliFerreira.dto.categoria.CategoriaRequestDto;
import com.example.provaapiIsabeliFerreira.dto.categoria.CategoriaResponseDto;
import com.example.provaapiIsabeliFerreira.exception.CategoriaNaoExisteException;
import com.example.provaapiIsabeliFerreira.exception.ProdutoNaoExisteException;
import com.example.provaapiIsabeliFerreira.mapper.CategoriaMapper;
import com.example.provaapiIsabeliFerreira.model.Categoria;
import com.example.provaapiIsabeliFerreira.repository.CategoriaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;
    private final CategoriaMapper categoriaMapper;

    public CategoriaResponseDto criarCategoria(CategoriaRequestDto requestDto) {

        if(categoriaRepository.existsByNome(requestDto.nome())){
            throw  new RuntimeException("categoria ja existe");
        }
        return categoriaMapper.toResponseDto(categoriaRepository.save(categoriaMapper.toEntity(requestDto)));

    }

    public List<CategoriaResponseDto> listarTodasCategorias() {
        return categoriaRepository.findAll()
                .stream()
                .map(categoriaMapper:: toResponseDto)
                .toList();
    }

    public CategoriaResponseDto buscarCategoriaPorId(Long id) {
        return  categoriaMapper.toResponseDto(
                categoriaRepository.findById(id).orElseThrow(CategoriaNaoExisteException::new));
    }

    public CategoriaResponseDto atualizarCategoria(Long id, CategoriaRequestDto requestDto) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new CategoriaNaoExisteException());

        categoria = categoriaMapper.toUpdate(categoria,requestDto);

        return categoriaMapper.toResponseDto(categoriaRepository.save(categoria));
    }

  public void deletarCategoria(Long id){
         if(!categoriaRepository.existsById(id)){
             throw  new CategoriaNaoExisteException();
         }
         categoriaRepository.deleteById(id);
  }

}
