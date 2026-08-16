package edu.ifpr.restaurante.services;

import edu.ifpr.restaurante.repositories.ProdutoRepository;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.ifpr.restaurante.enums.CategoriaProduto;
import edu.ifpr.restaurante.exceptions.ProdutoJaExisteException;
import edu.ifpr.restaurante.exceptions.ProdutoNaoEncontradoException;
import edu.ifpr.restaurante.models.Produto;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public List<Produto> listar() {
        return produtoRepository.findAll();
    }

    public List<Produto> buscarPorNomeECategoria(String nome, CategoriaProduto categoria) {

        return produtoRepository.findByNomeContainingIgnoreCaseAndCategoria(nome, categoria);
    }

    public List<Produto> buscarPorNome(String nome) {
        return produtoRepository.findByNomeContainingIgnoreCase(nome);
    }

    public List<Produto> buscarPorCategoria( CategoriaProduto categoria) {
        return produtoRepository.findByCategoria(categoria);
    }

    public Produto salvar(Produto produto) {
        if (produtoRepository.existsByNome(produto.getNome())) {
            throw new ProdutoJaExisteException("Já existe um produto com este nome");
        }

        return produtoRepository.save(produto);
    }

    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException("Produto não encontrado"));
    }

    public Produto atualizar(Long id, Produto produto) {
        if (produtoRepository.existsByNome(produto.getNome())) {
            throw new ProdutoJaExisteException("Já existe um produto com este nome");
        }

        Produto existente = buscarPorId(id);

        existente.setNome(produto.getNome());
        existente.setDescricao(produto.getDescricao());
        existente.setCategoria(produto.getCategoria());
        existente.setPreco(produto.getPreco());
        existente.setDisponivel(produto.getDisponivel());

        return produtoRepository.save(existente);
    }

    public void excluir(Long id) {
        produtoRepository.deleteById(id);
    }

}
