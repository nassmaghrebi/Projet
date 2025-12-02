package com.example.shop;

import org.springframework.data.domain.Page;
import java.util.List;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {


    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/")
    public String index(Model model, HttpSession session) {

        User user = (User) session.getAttribute("user");
        if (user != null) {
            model.addAttribute("user", user);
        }
        
        List<Product> products = productRepository.findTop20ByOrderByIdAsc();
        model.addAttribute("products", products);

        return "index";
    }

    @GetMapping("/basket")
    public String basket(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user != null) {
            model.addAttribute("user", user);
        }
        return "basket";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
