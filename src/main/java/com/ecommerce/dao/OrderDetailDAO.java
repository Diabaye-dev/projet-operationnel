package com.ecommerce.dao;

import com.ecommerce.model.OrderDetail;
import java.util.List;
import java.util.Optional;

public interface OrderDetailDAO {
    Optional<OrderDetail> findById(int id);
    List<OrderDetail> findAll();
    List<OrderDetail> findByOrderId(int orderId);
    OrderDetail save(OrderDetail orderDetail);
    boolean update(OrderDetail orderDetail);
    boolean delete(int id);
}
