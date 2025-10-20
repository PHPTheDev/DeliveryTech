package com.deliverytech.delivery_api.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Entity; 
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.*;

// Entidade Cliente
@Entity
@Data
public class Cliente{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 
    private String nome; 
    private String email; 
    private String telefone; 
    private String endereco; 
    private boolean ativo; 


    // @Builder.Default // <-- Corrige o aviso do Lombok
    // private LocalDateTime dataCriacao = LocalDateTime.now();
 
    @OneToMany(mappedBy = "cliente") 
    private List<Pedido> pedidos; 

    public void inativar() {
        this.ativo = false;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public void setTelefone(String telefone){
        this.telefone = telefone;
    }

    public void setEndereco(String endereco){
        this.endereco = endereco;
    }

    public void setAtivo(boolean ativo){
        this.ativo = ativo;
    }

    public String getNome(){
        return this.nome;
    }

    public String getEmail(){
        return this.email;
    }

    public String getTelefone(){
        return this.telefone;
    }

    public String getEndereco(){
        return this.endereco;
    }

    public boolean isAtivo(){
        return this.ativo == true;
    }
}