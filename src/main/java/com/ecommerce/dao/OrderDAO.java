package com.ecommerce.dao;

import com.ecommerce.model.Order;
import java.util.List;
import java.util.Optional;

public interface OrderDAO {
    Optional<Order> findById(int id);
    List<Order> findAll();
    List<Order> findByClientId(int clientId);
    Order save(Order order);
    boolean update(Order order);
    boolean delete(int id);
}
