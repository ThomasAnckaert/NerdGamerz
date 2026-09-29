package com.spring.NerdGamerz.controller;
import com.spring.NerdGamerz.model.Product;
import com.spring.NerdGamerz.model.User;
import com.spring.NerdGamerz.service.CartService;
import com.spring.NerdGamerz.service.CategorieService;
import com.spring.NerdGamerz.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/")
public class HomePageController {
    private ProductService ps;
    private CategorieService cs;
    private CartService cas;
    @Autowired
    public HomePageController(ProductService ps, CategorieService cs, CartService cas) {
        this.ps = ps;
        this.cs = cs;
        this.cas = cas;
    }

    @GetMapping
    public String getHomePage(Model args){
        args.addAttribute("products", ps.getAllProducts());
        args.addAttribute("categories", cs.getAllCategories());
        return "homepage";
    }

    @GetMapping("/products/{id}")
    public String getProductPage(@PathVariable("id") Integer id, Model args){
        Product p = ps.getProductById(id);
        args.addAttribute("product", p);
        return "productpage";
    }

    @RequestMapping(value="/products/categorie", method = {RequestMethod.GET, RequestMethod.POST})
    public String produitsParCategorie(@RequestParam(required = false) Integer categorieId, Model args, @CookieValue(value="categorieId", required = false) String cookieCategorieId, HttpServletResponse response) {
        if(categorieId == null){
            if(cookieCategorieId == null){
                return "redirect:/";
            }
            categorieId = Integer.parseInt(cookieCategorieId);
        } else {
            Cookie cookie = new Cookie("categorieId",  String.valueOf(categorieId));
            cookie.setMaxAge(60*60*24);
            cookie.setPath("/");
            response.addCookie(cookie);
        }

        List<Product> products = ps.getAllProductsFromACategorieId(categorieId);
        args.addAttribute("products", products);
        args.addAttribute("categories", cs.getAllCategories());
        return "homepage";
    }

    @PostMapping("/products/add/{productId}")
    public String addProductToCart(@RequestParam(name="quantity") Integer quantity, @PathVariable("productId") Integer productId, HttpSession session){
        Product p = ps.getProductById(productId);
        Double price = p.getPrix();
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if(auth != null && auth.isAuthenticated() && auth.getPrincipal() instanceof User){
            User user = (User)auth.getPrincipal();
            cas.addProductToCart(p, user, quantity);
        } else {
            cas.addProductToSessionCart(p, quantity, session);
        }
        return "redirect:/";
    }

    @GetMapping("/company")
    public String getCompanyPage(){
        return "company";
    }

}
