package com.re.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@SessionAttributes("cart")
public class CartController {

    @GetMapping("/")
    public String index(){
        return "index";
    }

    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("productId") String productId, HttpSession session){
        List<String> cart = (List<String>) session.getAttribute("myCart");
        if(cart == null){
            cart = new ArrayList<>();
        }

        cart.add(productId);

        session.setAttribute("myCart", cart);
        return "redirect:/checkout";
    }

    @GetMapping("/checkout")
    public String viewCheckout(HttpSession session, Model model){
        List<String> cart = (List<String>) session.getAttribute("myCart");

        if(cart == null || cart.isEmpty()){
            model.addAttribute("message", "Giỏ hàng của bạn đang trống");
        }
        else {
            model.addAttribute("message", "Bạn có " + cart.size() + " sản phẩm");
        }

        return "checkout-page";
    }
}
