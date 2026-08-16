package edu.ifpr.restaurante.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import edu.ifpr.restaurante.models.Cliente;
import edu.ifpr.restaurante.models.Funcionario;
import edu.ifpr.restaurante.repositories.ClienteRepository;
import edu.ifpr.restaurante.repositories.FuncionarioRepository;

@Service
public class AutenticacaoService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    @Autowired
    private PasswordEncoder encoder;

    public Object autenticar(String email, String senha) {

        Cliente cliente = clienteRepository.findByEmail(email);
        Funcionario funcionario = funcionarioRepository.findByEmail(email);

        if (cliente != null && funcionario != null) {
            throw new RuntimeException("E-mail duplicado entre cliente e funcionário");
        }

        if (funcionario != null && encoder.matches(senha, funcionario.getSenha())) {
            return funcionario;
        }

        if (cliente != null && encoder.matches(senha, cliente.getSenha())) {
            return cliente;
        }

        throw new RuntimeException("E-mail ou senha inválidos");
    }

}
