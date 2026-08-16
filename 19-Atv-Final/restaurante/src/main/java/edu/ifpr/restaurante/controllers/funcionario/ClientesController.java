package edu.ifpr.restaurante.controllers.funcionario;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import edu.ifpr.restaurante.exceptions.ClienteNaoEncontradoException;
import edu.ifpr.restaurante.exceptions.EmailJaCadastradoException;
import edu.ifpr.restaurante.models.Cliente;
import edu.ifpr.restaurante.services.ClienteService;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/clientes")
public class ClientesController {

    private final ClienteService clienteService;

    public ClientesController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public String listarClientes(@RequestParam(required = false) String campo,
                                 @RequestParam(required = false) String valor,
                                 Model model) {

        List<Cliente> clientes = clienteService.listar(campo, valor);

        model.addAttribute("clientes", clientes);
        model.addAttribute("campoSelecionado", campo);
        model.addAttribute("valor", valor);

        return "funcionario/clientes/listar";
    }

    @GetMapping("/cadastrar")
    public String cadastrarCliente(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "funcionario/clientes/cadastrar";
    }

    @PostMapping("/salvar")
    public String salvarCliente(@Valid Cliente cliente,
                                BindingResult result,
                                Model model,
                                RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("cliente", cliente);
            return "funcionario/clientes/cadastrar";
        }

        try {
            clienteService.salvar(cliente);
        } catch (EmailJaCadastradoException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("cliente", cliente);
            return "funcionario/clientes/cadastrar";
        }

        redirectAttributes.addFlashAttribute("sucesso", "Cliente cadastrado com sucesso");
        return "redirect:/clientes";
    }

    @GetMapping("/editar/{id}")
    public String editarCliente(@PathVariable Long id, Model model) {

        try {
            model.addAttribute("cliente", clienteService.buscarPorId(id));
        } catch (ClienteNaoEncontradoException e) {
            return "redirect:/clientes";
        }

        return "funcionario/clientes/editar";
    }

    @PostMapping("/atualizar/{id}")
    public String atualizarCliente(@PathVariable Long id,
                                   Cliente cliente,
                                   BindingResult result,
                                   Model model,
                                   RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("cliente", cliente);
            return "funcionario/clientes/editar";
        }

        try {
            clienteService.atualizar(id, cliente);
        } catch (EmailJaCadastradoException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("cliente", cliente);
            return "funcionario/clientes/editar";
        }

        redirectAttributes.addFlashAttribute("sucesso", "Cliente atualizado com sucesso");
        return "redirect:/clientes";
    }

    @PostMapping("/remover/{id}")
    public String removerCliente(@PathVariable Long id, RedirectAttributes redirectAttributes) {

        try {
            clienteService.excluir(id);
            redirectAttributes.addFlashAttribute("sucesso", "Cliente excluído com sucesso");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("erro", "Não foi possível excluir o cliente.");
        }

        return "redirect:/clientes";
    }

}
