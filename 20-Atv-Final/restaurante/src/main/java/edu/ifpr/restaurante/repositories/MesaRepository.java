package edu.ifpr.restaurante.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.ifpr.restaurante.enums.StatusMesa;
import edu.ifpr.restaurante.models.Mesa;

@Repository
public interface MesaRepository extends JpaRepository<Mesa, Long> {

    List<Mesa> findByNumeroAndStatus(Integer numero, StatusMesa status);
    List<Mesa> findByNumero(Integer numero);
    List<Mesa> findByStatus(StatusMesa status);

    boolean existsByNumero(Integer numero);

}