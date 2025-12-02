package com.example.shop;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToMany;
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
  

    @ManyToMany
    private List<Smartphone> smartphones = new ArrayList<>();

    public Accessoire(String name, Double price, String imageUrl, String description, TypeAccessoire type) {
        super(name, price, imageUrl, description);
        this.type = type;
    }

}
