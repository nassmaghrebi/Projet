package com.example.shop;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data 
@Entity
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Accessoire extends Product {


    @Enumerated(EnumType.STRING)
    private TypeAccessoire type;
  

    @ManyToOne
    private Smartphone smartphone;

    public Accessoire(String name, Double price, String imageUrl, String description, TypeAccessoire type) {
        super(name, price, imageUrl, description);
        this.type = type;
    }

}
