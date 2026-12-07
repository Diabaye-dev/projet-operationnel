package com.ecommerce.dao;

import com.ecommerce.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductDAO {
    Optional<Product> findById(int id);
    List<Product> findAll();
    Product save(Product product);
    boolean update(Product product);
    boolean delete(int id);
}
