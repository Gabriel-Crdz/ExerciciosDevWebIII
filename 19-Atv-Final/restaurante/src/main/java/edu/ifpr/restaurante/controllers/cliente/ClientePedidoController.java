package edu.ifpr.restaurante.controllers.cliente;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import edu.ifpr.restaurante.enums.StatusMesa;
import edu.ifpr.restaurante.models.Cliente;
import edu.ifpr.restaurante.services.MesaService;
import edu.ifpr.restaurante.services.PedidoService;
import edu.ifpr.restaurante.services.ProdutoService;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/cliente/pedidos")
public class ClientePedidoController {

    private final PedidoService pedidoService;
    private final MesaService mesaService;
    private final ProdutoService produtoService;

    public ClientePedidoController(PedidoService pedidoService, MesaService mesaService, ProdutoService produtoService) {
        this.pedidoService = pedidoService;
        this.mesaService = mesaService;
        this.produtoService = produtoService;
    }

    @GetMapping
    public String listar(HttpSession session, Model model) {
        Cliente cliente = clienteDaSessao(session);
        if (cliente == null) {
            return "redirect:/login";
        }

        model.addAttribute("pedidos", pedidoService.listarPorCliente(cliente.getId()));
        return "cliente/pedidos/listar";
    }

    @GetMapping("/cadastrar")
    public String cadastrar(HttpSession session, Model model) {
        if (clienteDaSessao(session) == null) {
            return "redirect:/login";
        }

        carregarFormulario(model);
        return "cliente/pedidos/cadastrar";
    }

    @PostMapping("/salvar")
    public String salvar(HttpSession session,
                         @RequestParam Long mesaId,
                         @RequestParam List<Long> produtoIds,
                         @RequestParam List<Integer> quantidades,
                         @RequestParam(required = false) Integer quantidadePessoas,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        Cliente cliente = clienteDaSessao(session);
        if (cliente == null) {
            return "redirect:/login";
        }

        try {
            pedidoService.criar(cliente.getId(), mesaId, produtoIds, quantidades, quantidadePessoas);
        } catch (RuntimeException e) {
            carregarFormulario(model);
            model.addAttribute("erro", e.getMessage());
            return "cliente/pedidos/cadastrar";
        }

        redirectAttributes.addFlashAttribute("sucesso", "Pedido criado com sucesso");
        return "redirect:/cliente/pedidos";
    }

    private void carregarFormulario(Model model) {
        model.addAttribute("mesas", mesaService.listarPorStatus(StatusMesa.LIVRE));
        model.addAttribute("produtos", produtoService.listar());
    }

    private Cliente clienteDaSessao(HttpSession session) {
        Object usuario = session.getAttribute("usuarioLogado");
        return usuario instanceof Cliente cliente ? cliente : null;
    }
}
