package com.example.floriantrial.Repository;


import com.example.floriantrial.Entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    List<Restaurant> findByIsOpenTrue();

    List<Restaurant> findByOwnerId(Long ownerId);
}