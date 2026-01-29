package com.example.figure.repository;

import com.example.figure.entity.Order;
import com.example.figure.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
    List<Order> findByUserOrderByCreatedAtDesc(User user);
    
    List<Order> findByStatus(String status);
    
    Optional<Order> findByOrderCode(String orderCode);
    
    int countByUser(User user);
    
    // Thêm method này nếu cần
    Optional<Order> findByIdAndUser(Long id, User user);
}