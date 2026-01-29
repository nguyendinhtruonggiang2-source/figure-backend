package com.example.figure.dto;

import com.example.figure.entity.Order;
import com.example.figure.entity.OrderItem;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;  // <-- Sửa từ java.util.Date
import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
public class OrderResponse {
    private Long id;
    private String orderCode;
    private String shippingName;
    private String shippingPhone;
    private String shippingEmail;
    private String shippingAddress;
    private String paymentMethod;
    private String status;
    private String note;
    private Double totalAmount;
    private LocalDateTime createdAt;  // <-- Sửa thành LocalDateTime
    private List<OrderItemResponse> items;
    
    public static OrderResponse fromEntity(Order order) {
        OrderResponse response = new OrderResponse();
        response.setId(order.getId());
        response.setOrderCode(order.getOrderCode());
        response.setShippingName(order.getShippingName());
        response.setShippingPhone(order.getShippingPhone());
        response.setShippingEmail(order.getShippingEmail());
        response.setShippingAddress(order.getShippingAddress());
        response.setPaymentMethod(order.getPaymentMethod());
        response.setStatus(order.getStatus());
        response.setNote(order.getNote());
        response.setTotalAmount(order.getTotalAmount());
        response.setCreatedAt(order.getCreatedAt());  // <-- Sẽ không lỗi nữa
        
        if (order.getItems() != null) {
            response.setItems(order.getItems().stream()
                    .map(OrderItemResponse::fromEntity)
                    .collect(Collectors.toList()));
        }
        
        return response;
    }
}