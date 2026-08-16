package edu.ifpr.restaurante.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.ifpr.restaurante.models.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Cliente findByEmail(String email);

    boolean existsByEmail(String email);

    List<Cliente> findByNomeContainingIgnoreCase(String nome);

    List<Cliente> findByEmailContainingIgnoreCase(String email);

    List<Cliente> findByTelefoneContainingIgnoreCase(String telefone);
}
