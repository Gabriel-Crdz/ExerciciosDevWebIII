package edu.ifpr.restaurante.controllers.funcionario;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import edu.ifpr.restaurante.enums.CategoriaProduto;
import edu.ifpr.restaurante.exceptions.ProdutoJaExisteException;
import edu.ifpr.restaurante.exceptions.ProdutoNaoEncontradoException;
import edu.ifpr.restaurante.models.Produto;
import edu.ifpr.restaurante.services.ProdutoService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequestMapping("/produtos")
public class ProdutoController {
     
    @Autowired
    private ProdutoService produtoService;

    @GetMapping("")
    public String listarProdutos(
        @RequestParam(required = false) String nome, 
        @RequestParam(required = false) CategoriaProduto categoria,
        Model model){       

        List<Produto> produtos;
        
        boolean temNome = nome != null && !nome.trim().isEmpty();
        boolean temCategoria = categoria != null;

        if (temNome && temCategoria) { // Consulta por Nome + Categoria
            produtos = produtoService.buscarPorNomeECategoria(nome, categoria);
        } 
        else if (temNome) { // Consulta por Nome
            produtos = produtoService.buscarPorNome(nome);
        } 
        else if (temCategoria) { // Consulta por Categoria
            produtos = produtoService.buscarPorCategoria(categoria);
        } 
        else { // Sem consulta
            produtos = produtoService.listar();
        }

        model.addAttribute("produtos", produtos);
        model.addAttribute("nome", nome);
        model.addAttribute("categoriaSelecionada", categoria);
        model.addAttribute("categorias", CategoriaProduto.values());

        return "funcionario/produtos/listar";
    }

    @GetMapping("/cadastrar")
    public String cadastrarProduto(Model model, Produto produto) {
        model.addAttribute("produto", produto);

        model.addAttribute("categorias", CategoriaProduto.values());
        return "funcionario/produtos/cadastrar";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid Produto produto, BindingResult result, Model model){
        if(result.hasErrors()){

            model.addAttribute("categorias", CategoriaProduto.values());

            return "funcionario/produtos/cadastrar";
        }

        try {
            produtoService.salvar(produto);
        } catch (ProdutoJaExisteException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("produto", produto);
            model.addAttribute("categorias", CategoriaProduto.values());
            return "funcionario/produtos/cadastrar";
        }

        return "redirect:/produtos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model){

        try {
            model.addAttribute("produto", produtoService.buscarPorId(id));
        } catch (ProdutoNaoEncontradoException e) {
            return "redirect:/produtos";
        }

        model.addAttribute("categorias",CategoriaProduto.values());

        return "funcionario/produtos/editar";
    }

    @PostMapping("/atualizar/{id}")
    public String atualizar(@PathVariable Long id, @Valid Produto produto, BindingResult result, Model model){
        
        if(result.hasErrors()){
            model.addAttribute("categorias", CategoriaProduto.values());

            return "funcionario/produtos/editar";
        }

        try {
            produtoService.atualizar(id, produto);
        } catch (ProdutoNaoEncontradoException e) {
            model.addAttribute("erro", e.getMessage());
            return "redirect:/produtos";
        }

        return "redirect:/produtos";
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id, RedirectAttributes redirectAttributes){

        try {
            produtoService.excluir(id);
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("erro", "Não foi possível excluir o produto.");
        }

        return "redirect:/produtos";
    }
}
