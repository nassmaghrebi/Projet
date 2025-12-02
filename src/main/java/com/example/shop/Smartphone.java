package com.example.shop;

import java.util.List;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data 
@Entity
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Smartphone extends Product {
    

    private String brand;
    private String color;
    private Integer storageCapacity;

    @ManyToMany(mappedBy = "smartphones")
    private List<Accessoire> accessoires;

    public Smartphone(String name, Double price, String imageUrl, String description, String brand, String color, Integer storageCapacity) {
        super(name, price, imageUrl, description);
        this.brand = brand;
        this.color = color;
        this.storageCapacity = storageCapacity;

    }

}
