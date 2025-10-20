package com.deliverytech.delivery_api
.entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

// Entidade Produto
@Entity
@Data
public class Produto{
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id; 
    private String nome; 
    private String descricao; 
    private BigDecimal preco; 
    private String categoria; 
    private boolean disponivel; 
 
    @ManyToOne 
    @JoinColumn(name = "restaurante_id") 
    private Restaurante restaurante;


    public void setRestaurante(Restaurante restaurante) {
        this.restaurante = restaurante;
    }

    public void setDisponivel(boolean b) {
        this.disponivel = b;
    }

    public void setPreco(BigDecimal preco){
        this.preco = preco;
    }

    public void setDescricao(String desc){
        this.descricao = desc;
    }

    public void setCategoria(String categ){
        this.categoria = categ;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getNome() {
        return this.nome;
    }

    public BigDecimal getPreco() {
        return this.preco;
    }

    public boolean getDisponivel() {
        return this.disponivel == true;
    }

    public String getDiscricao() {
        return this.descricao;
    }

    public String getCategoria() {
        return this.categoria;
    }

    public Restaurante getRestaurante(){
        return this.restaurante;
    }
}