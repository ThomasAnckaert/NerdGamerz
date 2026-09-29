package com.spring.NerdGamerz.configuration;

import com.spring.NerdGamerz.model.User;
import com.spring.NerdGamerz.service.CartService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CartMergingSuccessHandlerConfiguration extends SavedRequestAwareAuthenticationSuccessHandler {

    private final CartService cartService;

    public CartMergingSuccessHandlerConfiguration(CartService cartService) {
        this.cartService = cartService;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication)
            throws ServletException, IOException {
        User user = (User) authentication.getPrincipal();
        cartService.mergeCarts(request.getSession(), user);
        super.onAuthenticationSuccess(request, response, authentication);
    }
}