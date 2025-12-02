package com.example.shop;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;

@Controller
public class DashboardController {

    @Autowired
    private SmartphoneRepository smartphoneRepository;

    @Autowired
    private AccessoireRepository accessoireRepository;

    @Autowired
    private UserRepository usersRepository;

    @GetMapping("/dashboard")
    public String dashboard(@RequestParam(required = false, defaultValue = "") String section,
                            Model model,
                            HttpSession session) {

        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        if (!"ADMIN".equals(user.getRole())) {
            return "redirect:/";
        }

        model.addAttribute("user", user);

        model.addAttribute("section", section);

        model.addAttribute("smartphone", new Smartphone());
        model.addAttribute("accessoire", new Accessoire());

        model.addAttribute("smartphones", smartphoneRepository.findAll());
        model.addAttribute("accessoires", accessoireRepository.findAll());
        model.addAttribute("users", usersRepository.findAll());
        model.addAttribute("types", TypeAccessoire.values());

        model.addAttribute("couleurs", ProductController.getColorMap());
        //model.addAttribute("stockages", ProductController.getStorageMap());

        return "dashboard";
    }

    @GetMapping("/deleteSmartphone/{id}")
    public String deleteSmartphone(@PathVariable Long id, HttpSession session) {

        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/";
        }

        smartphoneRepository.deleteById(id);
        return "redirect:/dashboard?section=delete";
    }

    @GetMapping("/deleteAccessoire/{id}")
    public String deleteAccessoire(@PathVariable Long id, HttpSession session) {

        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/";
        }

        accessoireRepository.deleteById(id);
        return "redirect:/dashboard?section=deleteAccessoire";
    }

    @GetMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable Long id, HttpSession session) {

        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/";
        }

        usersRepository.deleteById(id);
        return "redirect:/dashboard?section=users";
    }


}
