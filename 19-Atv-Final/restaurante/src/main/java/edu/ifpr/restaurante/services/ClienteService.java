package edu.ifpr.restaurante.services;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import edu.ifpr.restaurante.exceptions.ClienteNaoEncontradoException;
import edu.ifpr.restaurante.exceptions.EmailJaCadastradoException;
import edu.ifpr.restaurante.models.Cliente;
import edu.ifpr.restaurante.repositories.ClienteRepository;
import edu.ifpr.restaurante.repositories.FuncionarioRepository;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final FuncionarioRepository funcionarioRepository;
    private final PasswordEncoder encoder;

    public ClienteService(ClienteRepository clienteRepository, FuncionarioRepository funcionarioRepository, PasswordEncoder encoder) {
        this.clienteRepository = clienteRepository;
        this.funcionarioRepository = funcionarioRepository;
        this.encoder = encoder;
    }

    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    public List<Cliente> listar(String campo, String valor) {
        if (valor == null || valor.isBlank()) {
            return findAll();
        }

        if ("nome".equals(campo)) {
            return clienteRepository.findByNomeContainingIgnoreCase(valor);
        }

        if ("email".equals(campo)) {
            return clienteRepository.findByEmailContainingIgnoreCase(valor);
        }

        if ("telefone".equals(campo)) {
            return clienteRepository.findByTelefoneContainingIgnoreCase(valor);
        }

        return findAll();
    }

    public Cliente salvar(Cliente cliente) {

        if (emailEmUso(cliente.getEmail(), null)) {
            throw new EmailJaCadastradoException("Email já cadastrado");
        }

        cliente.setSenha(encoder.encode(cliente.getSenha()));

        return clienteRepository.save(cliente);
    }

    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNaoEncontradoException("Cliente não encontrado"));
    }

    public Cliente atualizar(Long id, Cliente cliente) {
        Cliente existente = buscarPorId(id);

        if (emailEmUso(cliente.getEmail(), existente.getEmail())) {
            throw new EmailJaCadastradoException("Email já cadastrado");
        }

        existente.setNome(cliente.getNome());
        existente.setEmail(cliente.getEmail());
        existente.setTelefone(cliente.getTelefone());

        if (cliente.getSenha() != null && !cliente.getSenha().isBlank()) {
            existente.setSenha(encoder.encode(cliente.getSenha()));
        }

        return clienteRepository.save(existente);
    }

    public void excluir(Long id) {
        clienteRepository.deleteById(id);
    }

    private boolean emailEmUso(String novoEmail, String emailAtual) {
        if (novoEmail != null && novoEmail.equals(emailAtual)) {
            return false;
        }

        return clienteRepository.existsByEmail(novoEmail) || funcionarioRepository.existsByEmail(novoEmail);
    }

}
