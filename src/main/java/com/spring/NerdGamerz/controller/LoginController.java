package com.spring.NerdGamerz.controller;

import com.spring.NerdGamerz.model.User;
import com.spring.NerdGamerz.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/login")
public class LoginController {
    private UserService service;

    @Autowired
    public LoginController(UserService s){
        this.service = s;
    }

    @GetMapping
    public String getLoginPage(Model args){
        args.addAttribute("userLogin", new User());
        return "login";
    }

}
