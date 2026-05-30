package com.example.floriantrial.Service;


import com.example.floriantrial.Entity.Address;
import java.util.List;

public interface AddressService {

    Address addAddress(Address address);

    List<Address> getUserAddresses(Long userId);

    Address getDefaultAddress(Long userId);
}