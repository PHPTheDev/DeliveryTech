package com.deliverytech.delivery_api.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List; 

import com.deliverytech.enums.StatusPedido;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;

// Entidade Pedido
@Entity
@Data
public class Pedido{
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime dataPedido; 
    private String enderecoEntrega; 
    private BigDecimal subtotal; 
    private BigDecimal taxaEntrega; 
    private BigDecimal valorTotal; 
 
    @Enumerated(EnumType.STRING) 
    private StatusPedido status; 
 
    @ManyToOne 
    @JoinColumn(name = "cliente_id") 
    private Cliente cliente; 
 
    @ManyToOne 
    @JoinColumn(name = "restaurante_id") 
    private Restaurante restaurante; 
 
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL) 
    private List<ItemPedido> itens;

    public void adicionarItem(ItemPedido item) {
        this.itens.add(item);
    }

    public void confirmar() {
        this.status = StatusPedido.CONFIRMADO;
    }

    public void setStatus(StatusPedido status) {
        this.status = status;
    }

    public void setObservacoes(String string) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void setCliente(Cliente cliente){
        this.cliente = cliente;
    }

    public void setRestaurante(Restaurante restaurante){
        this.restaurante = restaurante;
    }
    
    public String getObservacoes() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public Restaurante getRestaurante() {
        return this.restaurante;
    }
    
    public StatusPedido getStatus(){
        return this.status;
    }
    


}