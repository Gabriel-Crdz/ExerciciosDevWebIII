package edu.ifpr.restaurante.config;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import edu.ifpr.restaurante.models.Cliente;
import edu.ifpr.restaurante.models.Funcionario;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        HttpSession session = request.getSession(false);
        String uri = request.getRequestURI();
        if (uri.startsWith("/logout")) {
            return true;
        }

        if (session == null) {
            response.sendRedirect("/login");
            return false;
        }

        Object usuario = session.getAttribute("usuarioLogado");
        boolean rotaCliente = uri.equals("/cliente") || uri.startsWith("/cliente/");

        if (usuario == null) {
            response.sendRedirect("/login");
            return false;
        }

        if (usuario instanceof Funcionario) {
            if (rotaCliente) {
                response.sendRedirect("/funcionario/home");
                return false;
            }
            return true;
        }

        if (usuario instanceof Cliente) {
            if (rotaCliente) {
                return true;
            }

            response.sendRedirect("/cliente/home");
            return false;
        }

        response.sendRedirect("/login");
        return false;
    }
}
