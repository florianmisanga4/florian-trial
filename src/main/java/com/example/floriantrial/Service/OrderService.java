package com.example.floriantrial.Service;


import com.example.floriantrial.Entity.Order;
import java.util.List;

public interface OrderService {

    Order placeOrder(Order order);

    List<Order> getOrdersByUser(Long userId);

    List<Order> getOrdersByRestaurant(Long restaurantId);

    Order updateStatus(Long orderId, String status);
}