package com.adilcer.productservice.service;

import com.adilcer.productservice.entity.Product;
import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<Product> findAll();
    Optional<Product> findById(Long id);
    Product save(Product product);
    Optional<Product> update(Long id, Product product);
    void delete(Long id);
    List<Product> searchByName(String name);
    List<Product> searchByCategory(String category);
}
