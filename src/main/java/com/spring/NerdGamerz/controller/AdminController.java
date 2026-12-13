package com.spring.NerdGamerz.controller;

import com.spring.NerdGamerz.data_access.utile.AuthorityConverter;
import com.spring.NerdGamerz.model.Authority;
import com.spring.NerdGamerz.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private UserService us;

    @Autowired
    public AdminController(UserService s){
        this.us = s;
    }

    @GetMapping
    public String getAdminPage(Model args){
        args.addAttribute("users", us.findAll());
        return "adminpage";
    }
}
