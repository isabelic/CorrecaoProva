package com.example.provaapiIsabeliFerreira.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "produto")
public class Produto {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nomeProduto;

    private String descricao;

    @Column(nullable = false)
    private BigDecimal preco;

    private LocalDate dataCadastro;

    @ManyToOne
    private Categoria categoria;




    public Produto( String nomeProduto, String descricao, BigDecimal preco, LocalDate dataCadastro) {
        this.nomeProduto = nomeProduto;
        this.descricao = descricao;
        this.preco = preco;
        this.dataCadastro = dataCadastro;
    }


}
