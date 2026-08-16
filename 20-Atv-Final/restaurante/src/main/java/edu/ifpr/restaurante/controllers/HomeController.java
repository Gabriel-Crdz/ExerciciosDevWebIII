package edu.ifpr.restaurante.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import edu.ifpr.restaurante.models.Produto;
import edu.ifpr.restaurante.services.ProdutoService;

@Controller
public class HomeController {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping("/")
    public String home(Model model) {

        List<Produto> produtos = produtoService.listar();

        model.addAttribute("produtos", produtos);
        return "home";
    }
}