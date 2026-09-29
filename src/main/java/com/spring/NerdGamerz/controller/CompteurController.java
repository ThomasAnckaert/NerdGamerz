package com.spring.NerdGamerz.controller;

import com.spring.NerdGamerz.service.CompteurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/compteur")
public class CompteurController {
    @Autowired
    public CompteurController(CompteurService service) {
        this.service = service;
    }

    private CompteurService service;

    @GetMapping
    public String getCompteurPage(Model args, HttpSession session) {
        if(session.getAttribute("nb") == null){
            session.setAttribute("nb", 0);
        }
        args.addAttribute("nb", session.getAttribute("nb"));
        return "compteur";
    }

    @PostMapping
    public String postCompteurPage(HttpSession session){
        session.setAttribute("nb", service.increment((int)session.getAttribute("nb")) );
        return "redirect:/compteur";
    }
}