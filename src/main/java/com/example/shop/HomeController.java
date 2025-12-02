package com.example.shop;

import org.springframework.data.domain.Page;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
    
    @Autowired
    SmartphoneRepository smartphoneRepository;

    @Autowired
    AccessoireRepository accessoireRepository;

    @GetMapping("/")
    public String index(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user != null) {
            model.addAttribute("user", user);
        }
        
        Page<Smartphone> smartphones = smartphoneRepository.findAll(Pageable.ofSize(20));
        smartphones.forEach(smartphone -> {
            System.out.println("Smartphone: " + smartphone.getBrand());
            List<Accessoire> accessoires = accessoireRepository.findBySmartphonesContaining(smartphone);
            accessoires.forEach(accessoire -> {
                System.out.println("  Accessoire: " + accessoire.getType());
            });
            smartphone.setAccessoires(accessoires);
        });
        model.addAttribute("smartphones", smartphones);
        System.out.println(smartphones);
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
