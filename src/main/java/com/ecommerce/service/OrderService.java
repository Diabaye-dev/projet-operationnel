package com.ecommerce.service;

import com.ecommerce.dao.OrderDAO;
import com.ecommerce.dao.impl.OrderDAOImpl;
import com.ecommerce.model.Order;

import java.util.List;
import java.util.Optional;

public class OrderService {
    private final OrderDAO orderDAO;

    public OrderService() {
        this.orderDAO = new OrderDAOImpl();
    }

    public OrderService(OrderDAO orderDAO) {
        this.orderDAO = orderDAO;
    }

    public Optional<Order> getOrderById(int id) {
        return orderDAO.findById(id);
    }

    public List<Order> getAllOrders() {
        return orderDAO.findAll();
    }

    public List<Order> getOrdersByClientId(int clientId) {
        return orderDAO.findByClientId(clientId);
    }

    public Order createOrder(Order order) {
        return orderDAO.save(order);
    }

    public boolean updateOrder(Order order) {
        return orderDAO.update(order);
    }

    public boolean deleteOrder(int id) {
        return orderDAO.delete(id);
    }
}
