package com.example.shop;

import com.example.shop.entity.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.HashMap;
import java.util.Map;

@Service
@SessionScope 
public class CartService {

    // Stocke le produit et sa quantité (Ex: iPhone X -> 2)
    private Map<Product, Integer> items = new HashMap<>();

    /**
     * Ajoute un produit au panier.
     * Si le produit existe déjà, on augmente la quantité (+1).
     */
    public void addProduct(Product product) {
        if (items.containsKey(product)) {
            items.put(product, items.get(product) + 1);
        } else {
            items.put(product, 1);
        }
    }

    /**
     * Supprime complètement une ligne du panier (peu importe la quantité).
     */
    public void removeProduct(Product product) {
        items.remove(product);
    }
    
    /**
     * Diminue la quantité d'un produit (-1).
     * Si la quantité tombe à 0, on supprime le produit.
     */
    public void decreaseQuantity(Product product) {
        if (items.containsKey(product)) {
            int currentQty = items.get(product);
            if (currentQty > 1) {
                items.put(product, currentQty - 1);
            } else {
                items.remove(product);
            }
        }
    }

    /**
     * Renvoie la map pour l'affichage dans le HTML.
     */
    public Map<Product, Integer> getItems() {
        return items;
    }

    /**
     * Calcule le prix total du panier.
     */
    public double getTotal() {
        return items.entrySet().stream()
                .mapToDouble(entry -> entry.getKey().getPrice() * entry.getValue())
                .sum();
    }

    /**
     * Compte le nombre total d'articles (pour le badge du panier).
     */
    public int getItemCount() {
        return items.values().stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    /**
     * Vide le panier (après une commande).
     */
    public void clearCart() {
        items.clear();
    }
}