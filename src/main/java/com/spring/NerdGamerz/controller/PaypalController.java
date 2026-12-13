package com.spring.NerdGamerz.controller;

import com.paypal.api.payments.Links;
import com.paypal.api.payments.Payment;
import com.paypal.api.payments.Transaction;
import com.spring.NerdGamerz.model.Cart;
import com.spring.NerdGamerz.model.User;
import com.spring.NerdGamerz.service.CartService;
import com.spring.NerdGamerz.service.PaypalService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class PaypalController {
    private PaypalService service;
    private CartService cs;
    public PaypalController(PaypalService service, CartService cs){
        this.service = service;
        this.cs = cs;
    }

    @GetMapping("/pay")
    public String pay(HttpSession session) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) auth.getPrincipal();
        if (user == null) {
            return "redirect:/login";
        }
        Cart cart = cs.getCartbyUserOrCreateIt(user);
        Double total = 0.0;
        if(cart.getPromocode() != null){
            total = cs.getCartPrice(session, user, cart.getPromocode());

        } else {
            total = cs.getCartPrice(session, user);

        }

        try {
            Payment p = service.createPayment(total, "EUR", "paypal", "sale", "Need money to feed my fish Bob", "https://localhost:8443/NerdGamerz/pay/cancel", "https://localhost:8443/NerdGamerz/pay/success", user.getId());
            for (Links link : p.getLinks()) {
                if ("approval_url".equals(link.getRel())) {
                    return "redirect:" + link.getHref();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/cart?error";
    }

    @GetMapping("/pay/success")
    public String paymentSucceeded(@RequestParam("paymentId") String paymentId, @RequestParam("PayerID") String payerId){
        try{
            Payment p = service.executePayment(paymentId, payerId);
            if("approved".equals(p.getState())){
                Transaction t = p.getTransactions().get(0);
                String custom = t.getCustom();
                Integer clientId = Integer.parseInt(custom.split(";")[0].split("=")[1]);
                Double paidPrice = Double.parseDouble(custom.split(";")[1].split("=")[1]);
                cs.setCartAsPaid(clientId, paidPrice);
                return "redirect:/cart?success";
            }
        } catch (Exception e){
            e.printStackTrace();
        }
        return "redirect:/cart?error";
    }

    @GetMapping("/pay/cancel")
    public String cancel(){
        return "redirect:/cart?cancel";
    }
}
