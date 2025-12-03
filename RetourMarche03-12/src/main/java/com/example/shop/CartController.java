package com.example.shop;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private ProductRepository productRepository;

    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addToCart(@RequestParam Long productId, @RequestParam int quantity,
            HttpSession session) {
        User user = (User) session.getAttribute("user");

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        for (int i = 0; i < quantity; i++) {
            cartService.addProduct(product, user);
        }

        Map<String, Object> response = new HashMap<>();
        response.put("cartCount", cartService.getItemCount());
        response.put("message", "Produit ajouté au panier !");

        return ResponseEntity.ok(response);
    }
}
