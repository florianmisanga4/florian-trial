package com.example.floriantrial.Service;


import com.example.floriantrial.Entity.MenuItem;
import java.util.List;

public interface MenuItemService {

    MenuItem createMenuItem(MenuItem menuItem);

    List<MenuItem> getAllMenuItems();

    List<MenuItem> getByRestaurant(Long restaurantId);

    List<MenuItem> getAvailableItems();
}