package com.example.provaapiIsabeliFerreira.repository;

import com.example.provaapiIsabeliFerreira.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    boolean existsByNome(String nome);
    boolean existsById(Long id);
}
