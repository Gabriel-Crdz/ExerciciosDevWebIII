package edu.ifpr.restaurante.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import edu.ifpr.restaurante.models.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
    Funcionario findByEmail(String email);

    boolean existsByEmail(String email);

    /* Query Personalizada */
    @Query("""
        SELECT f
        FROM Funcionario f
        WHERE LOWER(f.nome) LIKE LOWER(CONCAT('%', :valor, '%'))
        OR LOWER(f.email) LIKE LOWER(CONCAT('%', :valor, '%'))
        OR LOWER(f.telefone) LIKE LOWER(CONCAT('%', :valor, '%'))
    """)
    List<Funcionario> buscarPorValor(@Param("valor") String valor);

    List<Funcionario> findByTelefoneContainingIgnoreCase(String valor);

    List<Funcionario> findByEmailContainingIgnoreCase(String valor);

    List<Funcionario> findByNomeContainingIgnoreCase(String valor);
}
