package com.desafio.cadastro_clientes.config;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class CustomAccessDeniedHandler implements AccessDeniedHandler {

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response,
                       AccessDeniedException accessDeniedException) throws IOException, ServletException {

        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType("application/json;charset=UTF-8");

        String jsonPayload = "{\n" +
                "  \"erro\": \"Acesso negado\",\n" +
                "  \"mensagem\": \"Apenas usuários administradores possuem permissão para cadastrar ou alterar clientes.\"\n" +
                "}";

        response.getWriter().write(jsonPayload);
    }
}