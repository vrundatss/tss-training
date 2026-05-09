package com.tss.orderapp.repository;

import com.tss.orderapp.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.*;

public interface ProductRepository extends JpaRepository<Product , Long> {

    @Query("SELECT p from Product p WHERE p.price > :price")
    List<Product> findExpensiveProducts(@Param("price") Double price);
}
