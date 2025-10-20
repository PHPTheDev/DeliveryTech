package com.deliverytech.delivery_api.entity; 
 
import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

// Entidade ItemPedido 
@Entity 
@Data 
public class ItemPedido { 
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id; 
 
    private int quantidade; 
    private BigDecimal precoUnitario; 
    private BigDecimal subtotal; 
 
    @ManyToOne 
    @JoinColumn(name = "pedido_id") 
    private Pedido pedido; 
 
    @ManyToOne 
    @JoinColumn(name = "produto_id") 
    private Produto produto; 

    public void calcularSubtotal() {
        this.subtotal = this.precoUnitario.multiply(BigDecimal.valueOf(this.quantidade));
    }

    public void setPedido(Pedido pedido){
        this.pedido = pedido;
    }

    public void setProduto(Produto produto){
        this.produto = produto;
    }

    public void setQuantidade(int quantidade){
        this.quantidade = quantidade;
    }

    public void precoUnitario(BigDecimal preco){
        this.precoUnitario = preco;
    }


}