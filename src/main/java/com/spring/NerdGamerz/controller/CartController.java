package com.spring.NerdGamerz.controller;

import com.spring.NerdGamerz.data_access.dao.CartDao;
import com.spring.NerdGamerz.model.*;
import com.spring.NerdGamerz.service.CartService;
import com.spring.NerdGamerz.service.PromocodeService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class CartController {
    private CartService cs;
    private CartDao cdao;
    private PromocodeService ps;
    @Autowired
    public CartController(CartService cs, PromocodeService ps, CartDao cdao) {
        this.cs = cs; this.ps = ps; this.cdao = cdao;
    }

    @GetMapping("/cart")
    public String cartContent(Model args, HttpSession session, @RequestParam(name="code", required = false) String code){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Double total;
        Promocode promo = null;
        if(auth != null && auth.isAuthenticated() && auth.getPrincipal() instanceof User){
            User u = (User)auth.getPrincipal();
            List<CartLine> cls = cs.getAllCartLines(u);
            args.addAttribute("cartLines", cls);
            Cart cart = cs.getCartbyUserOrCreateIt(u);
            if(code != null && !code.isEmpty()){
                promo = ps.findByLabel(code);
                if(promo != null){
                    cart.setPromocode(promo);
                    cdao.editCart(cart);
                }
            } else {
                cart.setPromocode(null);
                cdao.editCart(cart);
            }
            total = cs.getCartPrice(session, u, promo);
        } else {
            List<CartLine> cls = (List<CartLine>) session.getAttribute("cart");
            args.addAttribute("unloggedCartLines", cls);
            total = cs.getCartPrice(session, null);
        }
        args.addAttribute("total", total);
        return "cart";
    }

    @PostMapping("/cart/update")
    public String cartContentUpdate(Model args, HttpSession session, @RequestParam("productId") Integer productId, @RequestParam("quantity") Integer quantity){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Double total;
        CartLine updatedLine = new CartLine();
        updatedLine.setProduct(new Product());
        updatedLine.getProduct().setId(productId);
        updatedLine.setStock(quantity);
        if(auth != null && auth.isAuthenticated() && auth.getPrincipal() instanceof User){
            User u = (User)auth.getPrincipal();
            cs.editCartLine(session, updatedLine, u);
            List<CartLine> cls = cs.getAllCartLines(u);
            args.addAttribute("cartLines", cls);
            total = cs.getCartPrice(session, u);
        } else {
            List<CartLine> cls = (List<CartLine>) session.getAttribute("cart");
            args.addAttribute("unloggedCartLines", cls);
            cs.editCartLine(session, updatedLine, null);
            total = cs.getCartPrice(session, null);
        }
        args.addAttribute("total", total);
        return "redirect:/cart";
    }

    @PostMapping("/cart/delete")
    public String deleteCartLine(Model args, HttpSession session, @RequestParam("cartLineToDeleteId") Integer cartLineToDeleteId){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Double total;
        if(auth != null && auth.isAuthenticated() && auth.getPrincipal() instanceof User){
            User u = (User)auth.getPrincipal();
            cs.deleteCartLine(cartLineToDeleteId, session, u);
            List<CartLine> cls = cs.getAllCartLines(u);
            args.addAttribute("cartLines", cls);
            total = cs.getCartPrice(session, u);
        } else {
            List<CartLine> cls = (List<CartLine>) session.getAttribute("cart");
            args.addAttribute("unloggedCartLines", cls);
            cs.deleteCartLine(cartLineToDeleteId, session,null);
            total = cs.getCartPrice(session, null);
        }
        args.addAttribute("total", total);
        return "redirect:/cart";
    }
}
