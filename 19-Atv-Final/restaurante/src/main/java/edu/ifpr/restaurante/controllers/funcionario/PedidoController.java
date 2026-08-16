package edu.ifpr.restaurante.controllers.funcionario;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import edu.ifpr.restaurante.enums.StatusPedido;
import edu.ifpr.restaurante.services.ClienteService;
import edu.ifpr.restaurante.services.MesaService;
import edu.ifpr.restaurante.services.PedidoService;
import edu.ifpr.restaurante.services.ProdutoService;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;
    private final ClienteService clienteService;
    private final MesaService mesaService;
    private final ProdutoService produtoService;

    public PedidoController(PedidoService pedidoService,
                            ClienteService clienteService,
                            MesaService mesaService,
                            ProdutoService produtoService) {
        this.pedidoService = pedidoService;
        this.clienteService = clienteService;
        this.mesaService = mesaService;
        this.produtoService = produtoService;
    }

    @GetMapping
    public String listar(@RequestParam(required = false) Long clienteId,
                         @RequestParam(required = false) String cliente,
                         @RequestParam(required = false) Integer mesa,
                         @RequestParam(required = false) StatusPedido status,
                         Model model) {
        model.addAttribute("pedidos", pedidoService.filtrar(clienteId, cliente, mesa, status));
        model.addAttribute("clienteFiltro",
                clienteId == null ? null : clienteService.buscarPorId(clienteId));
        model.addAttribute("statusOpcoes", StatusPedido.values());
        model.addAttribute("cliente", cliente);
        model.addAttribute("mesa", mesa);
        model.addAttribute("statusSelecionado", status);
        return "funcionario/pedidos/listar";
    }

    @GetMapping("/cadastrar")
    public String cadastrar(@RequestParam(required = false) Long clienteId, Model model) {
        carregarFormulario(model);
        model.addAttribute("clienteSelecionadoId", clienteId);
        return "funcionario/pedidos/cadastrar";
    }

    @PostMapping("/salvar")
    public String salvar(@RequestParam Long clienteId,
                         @RequestParam Long mesaId,
                         @RequestParam(required = false) List<Long> produtoIds,
                         @RequestParam(required = false) List<Integer> quantidades,
                         @RequestParam(required = false) Integer quantidadePessoas,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        try {
            pedidoService.criar(clienteId, mesaId, produtoIds, quantidades, quantidadePessoas);
        } catch (RuntimeException e) {
            carregarFormulario(model);
            model.addAttribute("clienteSelecionadoId", clienteId);
            model.addAttribute("erro", e.getMessage());
            return "funcionario/pedidos/cadastrar";
        }

        redirectAttributes.addFlashAttribute("sucesso", "Pedido criado com sucesso");
        return "redirect:/pedidos";
    }

    @PostMapping("/status/{id}")
    public String atualizarStatus(@PathVariable Long id,
                                  @RequestParam StatusPedido status,
                                  RedirectAttributes redirectAttributes) {
        try {
            pedidoService.atualizarStatus(id, status);
            redirectAttributes.addFlashAttribute("sucesso", "Status atualizado com sucesso");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }

        return "redirect:/pedidos";
    }

    private void carregarFormulario(Model model) {
        model.addAttribute("clientes", clienteService.findAll());
        model.addAttribute("mesas", mesaService.listar());
        model.addAttribute("produtos", produtoService.listar());
    }
}
