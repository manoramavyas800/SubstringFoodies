package org.telusko.fooddeliveryproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.telusko.fooddeliveryproject.model.Address;
import org.telusko.fooddeliveryproject.model.User;

import java.util.List;


import java.util.List;

public interface AddressRepository extends JpaRepository<Address, Long> {


    List<Address> findByUser(User user);


}
