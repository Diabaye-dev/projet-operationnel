package com.ecommerce.service;

import com.ecommerce.dao.OrderDetailDAO;
import com.ecommerce.dao.impl.OrderDetailDAOImpl;
import com.ecommerce.model.OrderDetail;

import java.util.List;
import java.util.Optional;

public class OrderDetailService {
    private final OrderDetailDAO orderDetailDAO;

    public OrderDetailService() {
        this.orderDetailDAO = new OrderDetailDAOImpl();
    }

    public OrderDetailService(OrderDetailDAO orderDetailDAO) {
        this.orderDetailDAO = orderDetailDAO;
    }

    public Optional<OrderDetail> getOrderDetailById(int id) {
        return orderDetailDAO.findById(id);
    }

    public List<OrderDetail> getAllOrderDetails() {
        return orderDetailDAO.findAll();
    }

    public List<OrderDetail> getOrderDetailsByOrderId(int orderId) {
        return orderDetailDAO.findByOrderId(orderId);
    }

    public OrderDetail createOrderDetail(OrderDetail orderDetail) {
        return orderDetailDAO.save(orderDetail);
    }

    public boolean updateOrderDetail(OrderDetail orderDetail) {
        return orderDetailDAO.update(orderDetail);
    }

    public boolean deleteOrderDetail(int id) {
        return orderDetailDAO.delete(id);
    }
}
