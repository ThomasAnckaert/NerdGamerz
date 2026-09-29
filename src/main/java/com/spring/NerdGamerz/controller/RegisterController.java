package com.spring.NerdGamerz.controller;
import com.spring.NerdGamerz.model.User;
import com.spring.NerdGamerz.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;


@Controller
@RequestMapping("/register")
public class RegisterController {
    private UserService service;

    @Autowired
    public RegisterController(UserService s){
        this.service = s;
    }

    @GetMapping
    public String getRegisterPage(Model args){
        args.addAttribute("user", new User());
        return "register";
    }

    @RequestMapping(method = RequestMethod.POST)
    public String sendRegisterInfos(@Valid @ModelAttribute("user") User user, BindingResult b, Model model){
        System.out.println(user.getPasswordConfirm());
        System.out.println(user.getPassword());
        if(b.hasErrors()){
            model.addAttribute("error", b.getFieldErrors().get(0));
            return "register";
        }
        try {
            if(user.getLastname().isBlank()) user.setLastname(null);
            if(user.getPhone().isBlank()) user.setPhone(null);
            if(user.getDeliveryAddress().isBlank()) user.setDeliveryAddress(null);
            service.createUser(new User(user.getFirstname(), user.getLastname(), user.getPassword(), user.getPhone(), user.getDeliveryAddress(), user.getId(), user.getEmail(), user.getPasswordConfirm()));

        } catch(Exception e){
            model.addAttribute("error", e.getMessage());
            return "register";
        }
        return "redirect:/login";
    }
}
