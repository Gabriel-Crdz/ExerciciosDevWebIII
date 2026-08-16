package edu.ifpr.restaurante.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;

import edu.ifpr.restaurante.models.Cliente;
import edu.ifpr.restaurante.models.Funcionario;
import edu.ifpr.restaurante.services.AutenticacaoService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
    
    @Autowired
    private AutenticacaoService authService;

    @GetMapping("/login")
    public String login(){

        return "login";
    }

    @PostMapping("/logar")
    public String logar(String email, String senha, HttpServletRequest request, Model model){
        try{
            Object usuario = authService.autenticar(email, senha);
            HttpSession session = request.getSession();
            request.changeSessionId();
            session.setAttribute("usuarioLogado", usuario);

            if (usuario instanceof Cliente) {
                return "redirect:/cliente/home";
            }
            else if (usuario instanceof Funcionario) {
                return "redirect:/funcionario/home";
            }
            else{
                model.addAttribute("erro", "Usuario não identificado");
            }
        } catch (Exception e){
            model.addAttribute("erro", "E-mail ou senha invalidos");

            return "login";
        }

        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();

        return "redirect:/";
    }

}
