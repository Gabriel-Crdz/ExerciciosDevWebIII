package edu.ifpr.restaurante.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import edu.ifpr.restaurante.exceptions.EmailJaCadastradoException;
import edu.ifpr.restaurante.exceptions.FuncionarioNaoEncontradoException;
import edu.ifpr.restaurante.models.Funcionario;
import edu.ifpr.restaurante.repositories.ClienteRepository;
import edu.ifpr.restaurante.repositories.FuncionarioRepository;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private PasswordEncoder encoder;


    public List<Funcionario> listar(String campo, String valor){
        
        if(campo == null){
            return funcionarioRepository.findAll();
        }
        else if(campo.equals("nome")){
            return funcionarioRepository.findByNomeContainingIgnoreCase(valor);
        }
        else if(campo.equals("email")){
            return funcionarioRepository.findByEmailContainingIgnoreCase(valor);
        }
        else if(campo.equals("telefone")){
            return funcionarioRepository.findByTelefoneContainingIgnoreCase(valor);
        }

        return funcionarioRepository.findAll();
    }

    public Funcionario salvar(Funcionario funcionario){
        
        if(emailEmUso(funcionario.getEmail(), null)){
            throw new EmailJaCadastradoException("Email já cadastrado");
        }

        funcionario.setSenha(encoder.encode(funcionario.getSenha()));
        
        return funcionarioRepository.save(funcionario);
    }

    public boolean existeAdmin(){
        return funcionarioRepository.existsByEmail("admin@gmail.com");
    }

    public Funcionario criarAdminSeNaoExistir() {
        if (existeAdmin()) {
            return funcionarioRepository.findByEmail("admin@gmail.com");
        }

        Funcionario admin = new Funcionario();
        admin.setNome("Administrador");
        admin.setEmail("admin@gmail.com");
        admin.setTelefone("00000");
        admin.setSenha("123456");

        return salvar(admin);
    }

    public Funcionario buscarPorId(Long id){
        return funcionarioRepository.findById(id)
                .orElseThrow(() -> new FuncionarioNaoEncontradoException("Funcionario não encontrado"));
    }

    public Funcionario atualizar(Long id, Funcionario funcionario){
        Funcionario existente = buscarPorId(id);

        if(emailEmUso(funcionario.getEmail(), existente.getEmail())){
            throw new EmailJaCadastradoException("Email já cadastrado");
        }

        existente.setNome(funcionario.getNome());
        existente.setEmail(funcionario.getEmail());
        if (funcionario.getSenha() != null && !funcionario.getSenha().isBlank()) {
            existente.setSenha(encoder.encode(funcionario.getSenha()));
        }
        existente.setTelefone(funcionario.getTelefone());
        return funcionarioRepository.save(existente);
    }

    public void excluir(Long id){
        funcionarioRepository.deleteById(id);
    }

    private boolean emailEmUso(String novoEmail, String emailAtual) {
        if (novoEmail != null && novoEmail.equals(emailAtual)) {
            return false;
        }

        return funcionarioRepository.existsByEmail(novoEmail) || clienteRepository.existsByEmail(novoEmail);
    }
}
