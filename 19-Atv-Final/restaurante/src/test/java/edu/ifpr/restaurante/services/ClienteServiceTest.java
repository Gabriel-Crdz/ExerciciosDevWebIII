package edu.ifpr.restaurante.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import edu.ifpr.restaurante.models.Cliente;
import edu.ifpr.restaurante.repositories.ClienteRepository;
import edu.ifpr.restaurante.repositories.FuncionarioRepository;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private FuncionarioRepository funcionarioRepository;

    @Mock
    private PasswordEncoder encoder;

    @InjectMocks
    private ClienteService clienteService;

    @Test
    void deveSalvarClienteComSenhaCriptografada() {
        Cliente cliente = new Cliente();
        cliente.setNome("Ana");
        cliente.setEmail("ana@email.com");
        cliente.setSenha("123456");

        when(clienteRepository.existsByEmail(anyString())).thenReturn(false);
        when(funcionarioRepository.existsByEmail(anyString())).thenReturn(false);
        when(encoder.encode("123456")).thenReturn("hash");
        when(clienteRepository.save(any(Cliente.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Cliente salvo = clienteService.salvar(cliente);

        assertNotNull(salvo);
        assertEquals("hash", salvo.getSenha());
        verify(clienteRepository).save(cliente);
    }

    @Test
    void deveAtualizarDadosDoCliente() {
        Cliente existente = new Cliente();
        existente.setId(1L);
        existente.setNome("Ana");
        existente.setEmail("ana@email.com");
        existente.setSenha("old");
        existente.setTelefone("1111");

        Cliente atualizado = new Cliente();
        atualizado.setNome("Ana Souza");
        atualizado.setEmail("ana.souza@email.com");
        atualizado.setSenha("654321");
        atualizado.setTelefone("2222");

        when(clienteRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(clienteRepository.existsByEmail("ana.souza@email.com")).thenReturn(false);
        when(funcionarioRepository.existsByEmail("ana.souza@email.com")).thenReturn(false);
        when(encoder.encode("654321")).thenReturn("hash2");
        when(clienteRepository.save(any(Cliente.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Cliente resultado = clienteService.atualizar(1L, atualizado);

        assertEquals("Ana Souza", resultado.getNome());
        assertEquals("ana.souza@email.com", resultado.getEmail());
        assertEquals("hash2", resultado.getSenha());
        assertEquals("2222", resultado.getTelefone());
    }
}
