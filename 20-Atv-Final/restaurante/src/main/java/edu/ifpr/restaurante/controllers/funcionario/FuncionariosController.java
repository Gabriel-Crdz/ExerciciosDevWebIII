package edu.ifpr.restaurante.controllers.funcionario;

import edu.ifpr.restaurante.services.FuncionarioService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import edu.ifpr.restaurante.exceptions.EmailJaCadastradoException;
import edu.ifpr.restaurante.exceptions.FuncionarioNaoEncontradoException;
import edu.ifpr.restaurante.models.Funcionario;



@Controller
@RequestMapping("/funcionarios")
public class FuncionariosController {

    @Autowired
    private FuncionarioService funcionarioService;

    @GetMapping("/criar-admin")
    public String criarAdmin() {
        funcionarioService.criarAdminSeNaoExistir();
        return "redirect:/login";
    }

    @GetMapping
    public String listar(
        @RequestParam(required = false) String valor,
        @RequestParam(required = false) String campo,
        Model model){

        List<Funcionario> funcionarios = funcionarioService.listar(campo, valor);
        
        model.addAttribute("campoSelecionado", campo);
        model.addAttribute("valor", valor);
        model.addAttribute("funcionarios", funcionarios);
        
        return "funcionario/funcionarios/listar";
    }

    @GetMapping("/cadastrar")
    public String cadastrar(Model model){

        model.addAttribute("funcionario", new Funcionario());

        return "funcionario/funcionarios/cadastrar";
    }

   @PostMapping("/salvar")
    public String salvar(@Valid Funcionario funcionario,BindingResult result,Model model){

        if(result.hasErrors()){
            model.addAttribute("funcionario", funcionario);
            return "funcionario/funcionarios/cadastrar";
        }

        try {
            funcionarioService.salvar(funcionario);
        } catch (EmailJaCadastradoException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("funcionario", funcionario);
            return "funcionario/funcionarios/cadastrar";
        }

        return "redirect:/funcionarios";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model){
        
        try {
            model.addAttribute("funcionario", funcionarioService.buscarPorId(id));
        } catch (FuncionarioNaoEncontradoException e) {
            return "redirect:/funcionarios";
        }

        return "funcionario/funcionarios/editar";
    }

    @PostMapping("/atualizar/{id}")
    public String atualizar(@PathVariable Long id, Funcionario funcionario, BindingResult result, Model model){
        
        if(result.hasErrors()){
            model.addAttribute("funcionario", funcionario);

            return "funcionario/funcionarios/editar";
        }

        try {
            funcionarioService.atualizar(id, funcionario);
        } catch (EmailJaCadastradoException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("funcionario", funcionario);
            return "funcionario/funcionarios/editar";
        }

        return "redirect:/funcionarios";
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id, RedirectAttributes redirectAttributes){
        try {
            funcionarioService.excluir(id);
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("erro", "Não foi possível excluir o funcionário.");
        }

        return "redirect:/funcionarios";
    }

}
