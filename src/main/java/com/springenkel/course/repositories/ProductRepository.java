package com.springenkel.course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springenkel.course.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}
