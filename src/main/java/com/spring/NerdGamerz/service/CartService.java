package com.spring.NerdGamerz.service;

import com.spring.NerdGamerz.data_access.dao.*;
import com.spring.NerdGamerz.model.*;
import com.spring.NerdGamerz.model.*;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.spring.NerdGamerz.data_access.dao.CartDataAccess;
import com.spring.NerdGamerz.data_access.dao.CartLineDataAccess;
import com.spring.NerdGamerz.data_access.dao.ProductDataAccess;
import com.spring.NerdGamerz.data_access.dao.UserDataAccess;
import com.spring.NerdGamerz.model.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class CartService {
    private CartDataAccess cda;
    private CartLineDataAccess clda;
    private UserDataAccess uda;
    private ProductDataAccess pda;

    public CartService(CartDataAccess cda, CartLineDataAccess clda, UserDataAccess uda, ProductDataAccess pda) {
        this.cda = cda;
        this.clda = clda;
        this.uda = uda;
        this.pda = pda;
    }

    public Cart getCartbyUserOrCreateIt(User u){
        Cart c = cda.getCurrentCart(u.getId());
        if(c == null){
            c = new Cart();
            c.setCustomer(u);
            cda.addCart(c);
        }
        return c;
    }

    public void addProductToCart(Product p, User u, int quantity){
        Cart c = getCartbyUserOrCreateIt(u);
        CartLine cl = clda.findByCartIdAndProductId(c.getId(), p.getId());
        if(cl == null){
            cl = new CartLine();
            cl.setCart(c);
            cl.setProduct(p);
            cl.setStock(quantity);
            cl.setTotalPriceLine(quantity * p.getPrix());
            clda.addCartLine(cl);
        } else {
            cl.setStock(cl.getStock() + quantity);
            cl.setTotalPriceLine(cl.getStock() * p.getPrix());
            clda.editCartLine(cl);
        }
    }

    public List<CartLine> getAllCartLines(User u){
        Cart c = getCartbyUserOrCreateIt(u);
        return clda.findByCartId(c.getId());
    }

    public void addProductToSessionCart(Product p, int quantity, HttpSession session){
        List<CartLine> cls = (List<CartLine>) session.getAttribute("cart");
        if(cls == null){
            cls = new ArrayList<>();
            session.setAttribute("cart", cls);
        }
        boolean alreadyExists = false;
        int i = 0;
        while (i < cls.size() && !alreadyExists){
            CartLine cl = cls.get(i);
            if(cl.getProduct().getId().equals(p.getId())){
                cl.setStock(cl.getStock() + quantity);
                cl.setTotalPriceLine(cl.getStock() * p.getPrix());
                alreadyExists = true;
            }
            i ++;
        }
        if(!alreadyExists){
            CartLine cl = new CartLine();
            cl.setProduct(p);
            cl.setStock(quantity);
            cl.setTotalPriceLine(quantity * p.getPrix());
            cls.add(cl);
        }
    }

    public void editCartLine(HttpSession session, CartLine cl, User u){
        if(u != null){
            Cart c = getCartbyUserOrCreateIt(u);
            CartLine clToUpdate = clda.findByCartIdAndProductId(c.getId(), cl.getProduct().getId());
            clToUpdate.setStock(cl.getStock());
            clToUpdate.setTotalPriceLine(cl.getStock() * clToUpdate.getProduct().getPrix());
            clda.editCartLine(clToUpdate);
        } else {
            List<CartLine> cls = (List<CartLine>) session.getAttribute("cart");
            int i = 0;
            CartLine clToUpdate = cls.get(i);
            while (i < cls.size() && !(clToUpdate.getProduct().getId().equals(cl.getProduct().getId()))){
                i ++;
                clToUpdate = cls.get(i);
            }
            if(i < cls.size()){
                clToUpdate.setStock(cl.getStock());
                clToUpdate.setTotalPriceLine(cl.getStock() * clToUpdate.getProduct().getPrix());
            }
        }
    }

    public void setCartAsPaid(Integer userId, Double paidPrice){
        Cart c = cda.getCurrentCart(userId);
        if(c != null){
            c.setPaid(true);
            c.setPaidPrice(paidPrice);
            cda.editCart(c);
        }
        List<CartLine> cls = clda.findByCartId(c.getId());
        for(CartLine cl: cls){
           cl.getProduct().setStock(cl.getProduct().getStock() - cl.getStock());
           pda.update(cl.getProduct());
        }
        getCartbyUserOrCreateIt(uda.findById(userId));
    }

    public void deleteCartLine(Integer clId, HttpSession session, User u){
        if(u != null){
            CartLine cl = clda.findById(clId);
            clda.delete(cl.getId());
        } else {
            List<CartLine> cls = (List<CartLine>) session.getAttribute("cart");
            if(cls != null){
                cls.removeIf(cartline->cartline.getProduct().getId().equals(clId));
                session.setAttribute("cart", cls);
            }
        }
    }

    public Double getCartPrice(HttpSession session, User u){
        List<CartLine> cartLines;
        if(u == null){
            cartLines = (List<CartLine>) session.getAttribute("cart");
        } else {
            cartLines = clda.findByCartId(getCartbyUserOrCreateIt(u).getId());
        }
        Double p = 0.0;
        if(cartLines != null){
            for(CartLine cl : cartLines){
                p += cl.getTotalPriceLine();
            }
        }
        return p;
    }

    public Double getCartPrice(HttpSession session, User u, Promocode promo){
        List<CartLine> cartLines;
        if(u == null){
            cartLines = (List<CartLine>) session.getAttribute("cart");
        } else {
            cartLines = clda.findByCartId(getCartbyUserOrCreateIt(u).getId());
        }
        Double p = 0.0;
        if(cartLines != null){
            for(CartLine cl : cartLines){
                p += cl.getTotalPriceLine();
            }
        }
        if(promo != null){
            Double promoValue = promo.getPromotion();
            if(promoValue < 1){
                p = p * (1 - promoValue);
            } else {
                p = p * promoValue;
            }
        }
        return p;
    }

    @Transactional
    public void mergeCarts(HttpSession session, User u){
        List<CartLine> unloggedCartLines = (List<CartLine>) session.getAttribute("cart");
        Cart loggedCart = getCartbyUserOrCreateIt(u);
        if(unloggedCartLines != null){
            for(CartLine cl : unloggedCartLines){
                CartLine line = clda.findByCartIdAndProductId(loggedCart.getId(), cl.getProduct().getId());
                if(line != null){
                    line.setStock(line.getStock() + cl.getStock());
                    line.setTotalPriceLine(line.getTotalPriceLine() + cl.getTotalPriceLine());
                    System.out.println(line.getId());
                    clda.editCartLine(line);
                } else {
                    cl.setCart(loggedCart);
                    clda.addCartLine(cl);
                }
            }
            session.removeAttribute("cart");
        }
    }
}
