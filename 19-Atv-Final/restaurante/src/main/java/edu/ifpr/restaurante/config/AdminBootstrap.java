package edu.ifpr.restaurante.config;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import edu.ifpr.restaurante.services.FuncionarioService;

@Component
public class AdminBootstrap {

    private final FuncionarioService funcionarioService;

    public AdminBootstrap(FuncionarioService funcionarioService) {
        this.funcionarioService = funcionarioService;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void criarAdminPadrao() {
        funcionarioService.criarAdminSeNaoExistir();
    }
}
