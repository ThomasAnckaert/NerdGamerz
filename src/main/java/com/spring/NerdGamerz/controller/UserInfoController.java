package com.spring.NerdGamerz.controller;

import com.spring.NerdGamerz.model.User;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class UserInfoController {
    @ModelAttribute("loggedUser")
    public User loggedUser(){
        Authentication a = SecurityContextHolder.getContext().getAuthentication();
        if(a != null && a.getPrincipal() instanceof User){
            return (User)a.getPrincipal();
        }
        return null;
    }
}
