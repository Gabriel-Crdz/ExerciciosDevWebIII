package edu.ifpr.restaurante.controllers.funcionario;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import edu.ifpr.restaurante.enums.StatusMesa;
import edu.ifpr.restaurante.exceptions.MesaNaoEncontradaException;
import edu.ifpr.restaurante.exceptions.NumeroJaExisteException;
import edu.ifpr.restaurante.exceptions.NumeroNegativoException;
import edu.ifpr.restaurante.exceptions.NumeroNuloException;
import edu.ifpr.restaurante.models.Mesa;
import edu.ifpr.restaurante.services.MesaService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequestMapping("/mesas")
public class MesaController {
    
    @Autowired
    private MesaService mesaService;

    @GetMapping
    public String listar(
        @RequestParam(required = false) StatusMesa status,
        @RequestParam(required = false) Integer numero,  
        Model model){

        List<Mesa> mesas;

        boolean temNumero = numero != null;
        boolean temStatus = status != null;

        if(temNumero && temStatus){
            mesas = mesaService.listarPorNumeroEStatus(numero, status);
        }
        else if(temNumero){
            mesas = mesaService.listarPorNumero(numero);
        }
        else if(temStatus){ // Consulta por status
            mesas = mesaService.listarPorStatus(status);
        }
        else{ // Sem consulta
            mesas = mesaService.listar();
        }

        model.addAttribute("mesas", mesas);
        model.addAttribute("numero", numero);
        model.addAttribute("statusSelecionado", status);
        model.addAttribute("statusOpcoes", StatusMesa.values());

        return "funcionario/mesas/listar";
    }

    @GetMapping("/cadastrar")
    public String cadastrar(Model model, Mesa mesa) {
        model.addAttribute("mesa", mesa);

        model.addAttribute("statusOpcoes", StatusMesa.values());

        return "funcionario/mesas/cadastrar";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid Mesa mesa, BindingResult result, Model model) {
        if(result.hasErrors()){
            model.addAttribute("statusOpcoes", StatusMesa.values());
            return "funcionario/mesas/cadastrar";
        }
        
        try {
            mesaService.salvar(mesa);
        } catch (NumeroJaExisteException | NumeroNegativoException | NumeroNuloException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("statusOpcoes", StatusMesa.values());
            return "funcionario/mesas/cadastrar";
        }

        return "redirect:/mesas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model){

        try {
            model.addAttribute("mesa", mesaService.buscarPorId(id));
        } catch (MesaNaoEncontradaException e) {
            return "redirect:/mesas";
        }

        model.addAttribute("statusOpcoes", StatusMesa.values());

        return "funcionario/mesas/editar";
    }

    @PostMapping("/atualizar/{id}")
    public String atualizar(@PathVariable Long id, @Valid Mesa mesa, BindingResult result, Model model){
        
        if(result.hasErrors()){
            model.addAttribute("statusOpcoes", StatusMesa.values());
            return "funcionario/mesas/editar";
        }
        
        try {
            mesaService.atualizar(id, mesa);
        } catch (MesaNaoEncontradaException e) {
            return "redirect:/mesas";
        } catch (NumeroJaExisteException | NumeroNegativoException | NumeroNuloException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("statusOpcoes", StatusMesa.values());
            return "funcionario/mesas/editar";
        }

        return "redirect:/mesas";
    }

    
    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        
        try {
            mesaService.excluir(id);
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("erro", "Não foi possível excluir a mesa.");
        }

        return "redirect:/mesas";
    }
    
    
}
