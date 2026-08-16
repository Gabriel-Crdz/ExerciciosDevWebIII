package edu.ifpr.restaurante.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.ifpr.restaurante.enums.CategoriaProduto;
import edu.ifpr.restaurante.models.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long>{

    /* Consultas Especificas */
    List<Produto> findByNomeContainingIgnoreCaseAndCategoria(String nome, CategoriaProduto categoria);
    List<Produto> findByNomeContainingIgnoreCase(String nome);
    List<Produto> findByCategoria(CategoriaProduto categoria);
    boolean existsByNome(String nome);

}
