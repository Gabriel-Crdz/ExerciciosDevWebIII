package edu.ifpr.restaurante.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import edu.ifpr.restaurante.enums.StatusPedido;
import edu.ifpr.restaurante.models.Cliente;
import edu.ifpr.restaurante.models.ItemPedido;
import edu.ifpr.restaurante.models.Mesa;
import edu.ifpr.restaurante.models.Pedido;
import edu.ifpr.restaurante.models.Produto;
import edu.ifpr.restaurante.repositories.ClienteRepository;
import edu.ifpr.restaurante.repositories.MesaRepository;
import edu.ifpr.restaurante.repositories.PedidoRepository;
import edu.ifpr.restaurante.repositories.ProdutoRepository;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final MesaRepository mesaRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoService(PedidoRepository pedidoRepository,
                         ClienteRepository clienteRepository,
                         MesaRepository mesaRepository,
                         ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.mesaRepository = mesaRepository;
        this.produtoRepository = produtoRepository;
    }

    public List<Pedido> listar() {
        return pedidoRepository.findAllComClienteEMesa();
    }

    public List<Pedido> listarPorCliente(Long clienteId) {
        return pedidoRepository.findByClienteIdComClienteMesaEProdutos(clienteId);
    }

    public List<Pedido> filtrar(Long clienteId, String cliente, Integer mesa, StatusPedido status) {
        return (clienteId == null ? listar() : listarPorCliente(clienteId)).stream()
                .filter(pedido -> cliente == null || cliente.isBlank()
                        || pedido.getCliente().getNome().toLowerCase().contains(cliente.toLowerCase())
                        || pedido.getCliente().getEmail().toLowerCase().contains(cliente.toLowerCase()))
                .filter(pedido -> mesa == null || pedido.getMesa().getNumero().equals(mesa))
                .filter(pedido -> status == null || pedido.getStatus() == status)
                .toList();
    }

    public Pedido criar(Long clienteId, Long mesaId, List<Long> produtoIds, List<Integer> quantidades, Integer quantidadePessoas) {
        if (produtoIds == null || produtoIds.isEmpty()) {
            throw new IllegalArgumentException("Selecione ao menos um produto");
        }

        if (quantidades == null || produtoIds.size() != quantidades.size()) {
            throw new IllegalArgumentException("Quantidade dos produtos inválida");
        }

        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado"));
        Mesa mesa = mesaRepository.findById(mesaId)
                .orElseThrow(() -> new IllegalArgumentException("Mesa não encontrada"));

        List<Produto> produtos = produtoRepository.findAllById(produtoIds);

        if (produtos.isEmpty()) {
            throw new IllegalArgumentException("Selecione ao menos um produto válido");
        }

        int pessoas = quantidadePessoas == null || quantidadePessoas < 1 ? 1 : quantidadePessoas;

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setMesa(mesa);
        pedido.setQuantidadePessoas(pessoas);
        pedido.setDataHora(LocalDateTime.now());
        pedido.setStatus(StatusPedido.ABERTO);
        
        double total = 0;
        for(int i = 0; i < produtoIds.size(); i++) {

            Integer quantidade = quantidades.get(i);

            // Ignora produtos com quantidade 0 ou negativa
            if (quantidade == null || quantidade <= 0) {
                continue;
            }
            Long produtoId = produtoIds.get(i);
            Produto produto = produtoRepository.findById(produtoId)
                .orElseThrow(() ->
                        new IllegalArgumentException( "Produto não encontrado: " + produtoId));

            ItemPedido item = new ItemPedido();

            item.setPedido(pedido);
            item.setProduto(produto);
            item.setQuantidade(quantidade);
            item.setPrecoUnitario(produto.getPreco());

            pedido.getItens().add(item);

            total += produto.getPreco() * quantidade;
        }

        if (pedido.getItens().isEmpty()) {
            throw new IllegalArgumentException("Selecione ao menos um produto com quantidade maior que zero.");
        }

        pedido.setTotal(total);
        pedido.setValorPorPessoa(total / pessoas);

        return pedidoRepository.save(pedido);
    }

    public Pedido atualizarStatus(Long pedidoId, StatusPedido status) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new IllegalArgumentException("Pedido não encontrado"));

        if (status == null) {
            throw new IllegalArgumentException("Status inválido");
        }

        pedido.setStatus(status);
        return pedidoRepository.save(pedido);
    }
}
