package edu.ifpr.restaurante.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration // Indica ao Spring que esta classe contém configurações da aplicação
public class SecurityConfig {
    
    /* Registra o método como um Bean gerenciado pelo Spring
       O objeto retornado ficará disponível no contexto da aplicação  */
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http // Inicia a configuração da segurança HTTP
        // .csrf(csrf -> csrf.disable()) // Desabilita a proteção CSRF (Cross-Site Request Forgery)

        .logout(logout -> logout.disable()); // desabilita o logout do Spring, permitindo o retorno ao home
        
        // .authorizeHttpRequests(auth -> auth // Configura as regras de autorização das requisições
        //         .anyRequest().permitAll() // Permite acesso a qualquer rota sem autenticação Ex.: "/", "/produtos"

        // Finaliza a configuração e devolve a cadeia de filtros
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
