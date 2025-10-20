package com.deliverytech.delivery_api.entity;

import java.math.BigDecimal;
import java.util.List; 

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

// Entidade Restaurante
@Entity
@Data
public class Restaurante{
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String categoria;
    private String endereco;
    private String telefone;
    private BigDecimal taxaEntrega;
    private String horarioFuncionamento;
    private BigDecimal avaliacao;
    private boolean ativo;
    private Integer tempoEntrega;

    @OneToMany(mappedBy = "restaurante") 
    private List<Produto> produtos; 
 
    @OneToMany(mappedBy = "restaurante") 
    private List<Pedido> pedidos; 

    public void setCategoria(String categ){
        this.categoria = categ;
    }

    public void setAvaliacao(BigDecimal ava){
        this.avaliacao = ava;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEndereco(String ende){
        this.endereco = ende;
    }

    public void setTelefone(String tele){
        this.telefone = tele;
    }

    public void setTaxaEntrega(BigDecimal taxa){
        this.taxaEntrega = taxa;
    }

    public void setAtivo(boolean ativo){
        this.ativo = ativo;
    }

    public boolean getAtivo() {
        return this.ativo;
    }

    public Long getId() {
        return this.id;
    }

    public String getNome(){
        return this.nome;
    }

    public BigDecimal getAvaliacao(){
        return this.avaliacao;
    }
}