package com.spring.NerdGamerz.configuration;

import com.spring.NerdGamerz.model.User;
import com.spring.NerdGamerz.service.CartService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component
public class LoginSuccessConfiguration implements AuthenticationSuccessHandler {
    private CartService cs;

    public LoginSuccessConfiguration(CartService cs) {
        this.cs = cs;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, FilterChain chain, Authentication authentication) throws IOException, ServletException {
        AuthenticationSuccessHandler.super.onAuthenticationSuccess(request, response, chain, authentication);
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException{
        HttpSession session = request.getSession();
        User u = (User)authentication.getPrincipal();
        cs.getCartbyUserOrCreateIt(u);
        cs.mergeCarts(session, u);
        response.sendRedirect("/NerdGamerz/");
    }
}
