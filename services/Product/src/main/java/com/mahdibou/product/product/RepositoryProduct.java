package com.mahdibou.product.product;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RepositoryProduct extends JpaRepository<Product,Integer> {
    List<Product> findAllByIdInOrderById(List<Integer> ids);}
