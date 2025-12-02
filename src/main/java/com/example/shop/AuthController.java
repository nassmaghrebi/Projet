package com.example.shop;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/register")
    public String register( @RequestParam String nom,
            @RequestParam String prenom,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String passwordConfirm,
            @RequestParam String telephone,
            Model model) {

                if (!password.equals(passwordConfirm)) {
                    model.addAttribute("error", "Les mots de passe ne correspondent pas");
                    model.addAttribute("showRegister", true);
                    return "login";
                }
       
                if(userRepository.existsByEmail(email)){
                    model.addAttribute("error", "Cet email est déjà utilisé, connectez-vous!");
                    return "login";
                }

                if(userRepository.existsByTelephone(telephone)){
                    model.addAttribute("error", "Ce téléphone est déjà utilisé, connectez-vous!");
                    return "login";
                }

                User user = new User();
                user.setNom(nom);
                user.setPrenom(prenom);
                user.setEmail(email);
                String hashed = passwordEncoder.encode(password);
                user.setPassword(hashed);
                user.setTelephone(telephone);
                user.setRole("USER");
                userRepository.save(user);

        return "redirect:/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                    @RequestParam String password,
                    Model model,
                    HttpSession session) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            model.addAttribute("error", "Aucun compte n'existe avec cet email.");
            return "login";
        }

        if (!passwordEncoder.matches(password, user.getPassword())) {
            model.addAttribute("error", "Mot de passe incorrect.");
            return "login";
        }

        session.setAttribute("user", user);
    return "redirect:/";
    }


    @GetMapping("/logout")
        public String logout(HttpSession session) {
            session.invalidate();
            return "redirect:/";
        }

}
