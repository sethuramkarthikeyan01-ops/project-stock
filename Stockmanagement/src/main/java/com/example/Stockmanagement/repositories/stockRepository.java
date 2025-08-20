package com.example.Stockmanagement.repositories;

import com.example.Stockmanagement.model.stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public interface stockRepository extends JpaRepository<stock,Integer> {
}
