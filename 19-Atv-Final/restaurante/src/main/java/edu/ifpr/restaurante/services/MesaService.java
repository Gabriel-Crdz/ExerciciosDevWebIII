package edu.ifpr.restaurante.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.ifpr.restaurante.enums.StatusMesa;
import edu.ifpr.restaurante.exceptions.MesaNaoEncontradaException;
import edu.ifpr.restaurante.exceptions.NumeroJaExisteException;
import edu.ifpr.restaurante.exceptions.NumeroNegativoException;
import edu.ifpr.restaurante.exceptions.NumeroNuloException;
import edu.ifpr.restaurante.models.Mesa;
import edu.ifpr.restaurante.repositories.MesaRepository;

@Service
public class MesaService {

    @Autowired
    MesaRepository mesaRepository;

    public List<Mesa> listarPorNumeroEStatus(Integer numero, StatusMesa status) {
        return mesaRepository.findByNumeroAndStatus(numero, status);
    }
    
    public List<Mesa> listarPorNumero(Integer numero){
        return mesaRepository.findByNumero(numero);
    }

    public List<Mesa> listarPorStatus(StatusMesa status) {
        return mesaRepository.findByStatus(status);
    }

    public List<Mesa> listar() {
        return mesaRepository.findAll();
    }

    public Mesa salvar(Mesa mesa){
        if(mesa.getNumero() == null){
            throw new NumeroNuloException("O Numero da mesa não pode ser nulo");
        }
        else if(mesa.getNumero() < 0){
            throw new NumeroNegativoException("O numero da mesa não pode ser negativo");
        }
        else if(mesaRepository.existsByNumero(mesa.getNumero())){
            throw new NumeroJaExisteException(mesa.getNumero());
        }

        return mesaRepository.save(mesa);
    }

    public Mesa buscarPorId(Long id){
        return mesaRepository.findById(id)
                .orElseThrow(() -> new MesaNaoEncontradaException("Mesa não encontrada"));
    }

    public Mesa atualizar(Long id, Mesa mesa){

        Mesa existente = buscarPorId(id);

        if(mesa.getNumero() == null){
            throw new NumeroNuloException("O Numero da mesa não pode ser nulo");
        }
        else if(mesa.getNumero() < 0){
            throw new NumeroNegativoException("O numero da mesa não pode ser negativo");
        }

        existente.setNumero(mesa.getNumero());
        existente.setStatus(mesa.getStatus());

        return mesaRepository.save(existente);
    }

    public void excluir(Long id) {
        mesaRepository.deleteById(id);
    }
}
