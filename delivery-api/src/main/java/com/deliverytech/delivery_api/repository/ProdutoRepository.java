package com.deliverytech.delivery_api.repository; 
 
import java.math.BigDecimal; 
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.deliverytech.delivery_api.entity.Produto;
import com.deliverytech.delivery_api.entity.Restaurante; 
 
@Repository 
public interface ProdutoRepository extends JpaRepository<Produto, Long> { 
 
    // Buscar produtos por restaurante 
    List<Produto> findByRestauranteAndDisponivelTrue(Restaurante restaurante); 
 
    // Buscar produtos por restaurante ID e disponivel 
    List<Produto> findByRestauranteIdAndDisponivelTrue(Long restauranteId); 
 
    // Buscar por ID
    Optional<Produto> findByRestauranteId(Long restauranteId);
    
    // Buscar por categoria 
    List<Produto> findByCategoria(String categoria);

    // Buscar por disponivel true
    List<Produto> findByDisponivelTrue();

    // Buscar por categoria e true
    List<Produto> findByCategoriaAndDisponivelTrue(String categoria); 
 
    // Buscar por nome contendo 
    List<Produto> findByNomeContainingIgnoreCaseAndDisponivelTrue(String nome); 
 
    // Buscar por faixa de preço 
    List<Produto> findByPrecoBetweenAndDisponivelTrue(BigDecimal precoMin, BigDecimal precoMax); 
 
    // Buscar produtos mais baratos que um valor 
    List<Produto> findByPrecoLessThanEqualAndDisponivelTrue(BigDecimal preco); 
 
    // Ordenar por preço 
    List<Produto> findByDisponivelTrueOrderByPrecoAsc(); 
    List<Produto> findByDisponivelTrueOrderByPrecoDesc(); 
 
    // Query customizada - produtos mais vendidos 
    @Query(value = "SELECT p.nome, COUNT(ip.produto_id) as quan􀆟dade_vendida " +
                        "FROM produto p " +
                        "LEFT JOIN item_pedido ip ON p.id = ip.produto_id " +
                        "GROUP BY p.id, p.nome " +
                        "ORDER BY quan􀆟dade_vendida DESC " +
                        "LIMIT 5", nativeQuery = true)
    List<Produto> findProdutosMaisVendidos(); 
 
    // Buscar por restaurante e categoria 
    @Query("SELECT p FROM Produto p WHERE p.restaurante.id = :restauranteId " + 
           "AND p.categoria = :categoria AND p.disponivel = true") 
    List<Produto> findByRestauranteAndCategoria(@Param("restauranteId") Long restauranteId, 
                                               @Param("categoria") String categoria); 
 
    // Contar produtos por restaurante 
    @Query("SELECT COUNT(p) FROM Produto p WHERE p.restaurante.id = :restauranteId AND p.disponivel = true") 
    Long countByRestauranteId(@Param("restauranteId") Long restauranteId); 
}