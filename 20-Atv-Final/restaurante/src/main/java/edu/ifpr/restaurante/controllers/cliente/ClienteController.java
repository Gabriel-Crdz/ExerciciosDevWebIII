package edu.ifpr.restaurante.controllers.cliente;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import edu.ifpr.restaurante.exceptions.EmailJaCadastradoException;
import edu.ifpr.restaurante.exceptions.ClienteNaoEncontradoException;
import edu.ifpr.restaurante.models.Cliente;
import edu.ifpr.restaurante.services.ClienteService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/cliente")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping("/cadastro")
    public String cadastrarCliente(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "cliente/cadastrar";
    }

    @PostMapping("/salvar")
    public String salvarCliente(@Valid Cliente cliente,
                                BindingResult result,
                                Model model,
                                RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("cliente", cliente);
            return "cliente/cadastrar";
        }

        try {
            clienteService.salvar(cliente);
        } catch (EmailJaCadastradoException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("cliente", cliente);
            return "cliente/cadastrar";
        }

        redirectAttributes.addFlashAttribute("sucesso", "Cadastro realizado com sucesso. Faça login.");
        return "redirect:/login";
    }

    @GetMapping("/perfil")
    public String perfil(HttpSession session, Model model) {

        Cliente clienteLogado = clienteDaSessao(session);
        if (clienteLogado == null) {
            return "redirect:/login";
        }

        try {
            model.addAttribute("cliente", clienteService.buscarPorId(clienteLogado.getId()));
        } catch (ClienteNaoEncontradoException e) {
            session.invalidate();
            return "redirect:/login";
        }

        return "cliente/perfil";
    }

    @GetMapping("/editar")
    public String editar(HttpSession session, Model model) {

        Cliente clienteLogado = clienteDaSessao(session);
        if (clienteLogado == null) {
            return "redirect:/login";
        }

        model.addAttribute("cliente",
                clienteService.buscarPorId(clienteLogado.getId()));

        return "cliente/editar";
    }

    @PostMapping("/atualizar")
    public String atualizar(HttpSession session,
                            Cliente cliente,
                            BindingResult result,
                            Model model,
                            RedirectAttributes redirectAttributes) {

        Cliente clienteLogado = clienteDaSessao(session);
        if (clienteLogado == null) {
            return "redirect:/login";
        }

        if (result.hasErrors()) {
            model.addAttribute("cliente", cliente);
            return "cliente/editar";
        }

        try {
            Cliente atualizado = clienteService.atualizar(clienteLogado.getId(), cliente);
            session.setAttribute("usuarioLogado", atualizado);

        } catch (EmailJaCadastradoException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("cliente", cliente);
            return "cliente/editar";
        }

        redirectAttributes.addFlashAttribute("sucesso", "Dados atualizados com sucesso");
        return "redirect:/cliente/perfil";
    }

    private Cliente clienteDaSessao(HttpSession session) {
        Object usuario = session.getAttribute("usuarioLogado");
        return usuario instanceof Cliente cliente ? cliente : null;
    }
}
