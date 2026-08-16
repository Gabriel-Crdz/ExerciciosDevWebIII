package edu.ifpr.restaurante.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.ifpr.restaurante.models.ItemPedido;

public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Long> {

}