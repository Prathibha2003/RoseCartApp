package com.rosecart.service;

import com.rosecart.dto.OrderDTO;
import com.rosecart.dto.OrderResponseDTO;
import java.util.List;

public interface OrderServiceI {
    OrderResponseDTO placeOrder(OrderDTO orderDTO);
    List<OrderResponseDTO> getAllOrders();
    List<OrderResponseDTO> getMyOrders(Long userId);
    OrderResponseDTO updateOrderStatus(Long orderId, String status);
    void cancelOrder(Long orderId);
}