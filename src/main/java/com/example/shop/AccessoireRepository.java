package com.example.shop;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccessoireRepository extends JpaRepository<Accessoire, Long> {
    List<Accessoire> findBySmartphonesContaining(Smartphone smartphone);
}
