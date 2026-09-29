package com.spring.NerdGamerz.controller;

import com.spring.NerdGamerz.model.EditProfileForm;
import com.spring.NerdGamerz.model.User;
import com.spring.NerdGamerz.service.UserService;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;

@Controller
public class EditProfileFormController {
    private UserService us;

    public EditProfileFormController(UserService us) {
        this.us = us;
    }

    @GetMapping("/editProfile")
    public String getUpdateProfilePage(Model model){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User u = (User)auth.getPrincipal();
        EditProfileForm form = new EditProfileForm();
        form.setFirstname(u.getFirstname());
        form.setLastname(u.getLastname());
        form.setEmail(u.getEmail());
        form.setPhone(u.getPhone());
        form.setDeliveryAddress(u.getDeliveryAddress());
        model.addAttribute("profileForm", form);
        return "profileForm";
    }

    @PostMapping("/editProfile/edit")
    public String editProfile(@Valid @ModelAttribute("profileForm") EditProfileForm form, BindingResult b, Model model){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User u = us.findByEmail(auth.getName());
        try{
            if(!auth.getName().equals(form.getEmail())) throw new Exception("Bien essayé looser");
            if(form.getLastname().isBlank()) form.setLastname(null);
            if(form.getPhone().isBlank()) form.setPhone(null);
            if(form.getDeliveryAddress().isBlank()) form.setDeliveryAddress(null);
            if(b.hasErrors()){
                model.addAttribute("error", b.getFieldErrors().get(0).getDefaultMessage());
                return "profileForm";
            }
            us.updateUser(u, form);
        } catch(Exception e){
            model.addAttribute("error", e.getMessage());
            return "profileForm";
        }
        Authentication updatedAuth = new UsernamePasswordAuthenticationToken(u, null, auth.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(updatedAuth);
        return "redirect:/";
    }
}
