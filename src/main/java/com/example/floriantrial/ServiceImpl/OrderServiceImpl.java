package com.example.floriantrial.ServiceImpl;


import com.example.floriantrial.Entity.Order;
import com.example.floriantrial.Entity.OrderItem;
import com.example.floriantrial.Entity.OrderStatus;
import com.example.floriantrial.Repository.OrderRepository;
import com.example.floriantrial.Service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository OrderRepository;

    @Override
    public Order placeOrder(Order order) {

        double total = 0;

        for (OrderItem item : order.getItems()) {
            item.setOrder(order);

            total += item.getPrice() * item.getQuantity();
        }

        order.setTotalPrice(total);
        order.setStatus(OrderStatus.PENDING);
        order.setCreatedAt(LocalDateTime.now());

        return orderRepository.save(order);
    }

    @Override
    public List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    @Override
    public List<Order> getOrdersByRestaurant(Long restaurantId) {
        return orderRepository.findByRestaurantId(restaurantId);
    }

    @Override
    public Order updateStatus(Long orderId, String status) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(OrderStatus.valueOf(status));

        return orderRepository.save(order);
    }
}