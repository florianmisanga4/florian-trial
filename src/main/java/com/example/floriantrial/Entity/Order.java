package com.example.floriantrial.Entity;


import jakarta.persistence.*;
import lombok.*;
import org.springframework.batch.infrastructure.item.database.Order;

@Entity
@Table(name = "order_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Link to Order
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    // Link to Menu Item
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "menu_item_id", nullable = false)
    private MenuItem menuItem;

    private Integer quantity;

    // IMPORTANT: store price at time of order
    private Double price;

    // OPTIONAL: subtotal for this item
    private Double subtotal;
}