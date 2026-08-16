package edu.ifpr.restaurante.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import edu.ifpr.restaurante.models.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    @Query("""
            SELECT DISTINCT p
            FROM Pedido p
            JOIN FETCH p.cliente
            JOIN FETCH p.mesa
            LEFT JOIN FETCH p.itens i
            LEFT JOIN FETCH i.produto
            """)
    List<Pedido> findAllComClienteEMesa();

    @Query("""
            SELECT DISTINCT p
            FROM Pedido p
            JOIN FETCH p.cliente
            JOIN FETCH p.mesa
            LEFT JOIN FETCH p.itens i
            LEFT JOIN FETCH i.produto
            WHERE p.cliente.id = :clienteId
            """)
    List<Pedido> findByClienteIdComClienteMesaEProdutos(@Param("clienteId") Long clienteId);
}
