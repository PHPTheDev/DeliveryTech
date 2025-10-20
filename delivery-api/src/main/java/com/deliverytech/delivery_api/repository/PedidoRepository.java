package com.deliverytech.delivery_api.repository; 
 
import java.math.BigDecimal;
import java.time.LocalDateTime; 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.deliverytech.delivery_api.entity.Cliente;
import com.deliverytech.delivery_api.entity.Pedido;
import com.deliverytech.enums.StatusPedido; 
 
@Repository 
public interface PedidoRepository extends JpaRepository<Pedido, Long> { 
 
    // Buscar pedidos por cliente 
    List<Pedido> findByClienteOrderByDataPedidoDesc(Cliente cliente); 
 
    // Buscar pedidos por cliente ID 
    List<Pedido> findByClienteIdOrderByDataPedidoDesc(Long clienteId); 
 
    // Buscar por status 
    List<Pedido> findByStatusOrderByDataPedidoDesc(StatusPedido status);

    // Buscar por top 10 
    List<Pedido> findTop10ByOrderByDataPedidoDesc();

    // Buscar pedidos por período 
    List<Pedido> findByDataPedidoBetween(LocalDateTime inicio, LocalDateTime fim);
    
    // Relatório - total de vendas por restaurante
    @Query("SELECT p.restaurante.nome, SUM(p.valorTotal) " +
                    "FROM Pedido p " +
                    "GROUP BY p.restaurante.id, p.restaurante.nome " +
                    "ORDER BY SUM(p.valorTotal) DESC")
    List<Object[]> calcularTotalVendasPorRestaurante();

    // Buscar pedidos com valor total acima de um determinado valor
    @Query("SELECT p FROM Pedido p WHERE p.valorTotal > :valor ORDER BY p.valorTotal DESC")
    List<Pedido> buscarPedidosComValorAcimaDe(@Param("valor") BigDecimal valor);

    // Relatório de pedidos por período
    @Query("SELECT p FROM Pedido p " +
                    "WHERE p.dataPedido BETWEEN :inicio AND :fim " +
                    "AND p.status = :status " +
                    "ORDER BY p.dataPedido DESC")
    List<Pedido> relatorioPedidosPorPeriodoEStatus(
                    @Param("inicio") LocalDateTime inicio,
                    @Param("fim") LocalDateTime fim,
                    @Param("status") StatusPedido status);
 
//     // Buscar pedidos do dia 
//     @Query("SELECT p FROM Pedido p WHERE DATE(p.dataPedido) = CURRENT_DATE ORDER BY p.dataPedido DESC") 
//     List<Pedido> findPedidosDodia(); 
 
//     // Buscar pedidos por restaurante 
//     @Query("SELECT p FROM Pedido p WHERE p.restaurante.id = :restauranteId ORDER BY p.dataPedido DESC") 
//     List<Pedido> findByRestauranteId(@Param("restauranteId") Long restauranteId); 
 
//     // Relatório - pedidos por status 
//     @Query("SELECT p.status, COUNT(p) FROM Pedido p GROUP BY p.status") 
//     List<Object[]> countPedidosByStatus(); 
 
//     // Pedidos pendentes (para dashboard) 
//     @Query("SELECT p FROM Pedido p WHERE p.status IN ('PENDENTE', 'CONFIRMADO', 'PREPARANDO') " + 
//            "ORDER BY p.dataPedido ASC") 
//     List<Pedido> findPedidosPendentes(); 
 
//     // Valor total de vendas por período 
//     @Query("SELECT SUM(p.valorTotal) FROM Pedido p WHERE p.dataPedido BETWEEN :inicio AND :fim " + 
//            "AND p.status NOT IN ('CANCELADO')") 
//     BigDecimal calcularVendasPorPeriodo(@Param("inicio") LocalDateTime inicio, 
//                                        @Param("fim") LocalDateTime fim); 
} 