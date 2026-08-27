package com.rosecart.service;

import com.rosecart.dto.OrderDTO;
import com.rosecart.dto.OrderResponseDTO;
import com.rosecart.entity.Order;
import com.rosecart.entity.Rose;
import com.rosecart.entity.User;
import com.rosecart.exception.RoseNotFoundException;
import com.rosecart.exception.UserNotFoundException;
import com.rosecart.repository.OrderRepository;
import com.rosecart.repository.RoseRepository;
import com.rosecart.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderServiceI {

    @Autowired private OrderRepository orderRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private RoseRepository roseRepository;

    private OrderResponseDTO toDTO(Order o) {
        OrderResponseDTO dto = new OrderResponseDTO();
        dto.setOrderId(o.getId());
        dto.setRoseName(o.getRose().getName());
        dto.setQuantity(o.getQuantity());
        dto.setTotalPrice(o.getTotalPrice());
        dto.setOccasion(o.getOccasion());
        dto.setDeliveryDate(o.getDeliveryDate());
        dto.setStatus(o.getStatus());
        dto.setCustomerName(o.getUser().getName());
        dto.setCreatedAt(o.getCreatedAt().toString());
        return dto;
    }

    @Override
    public OrderResponseDTO placeOrder(OrderDTO dto) {
        User user = userRepository.findById(dto.getUserId())
            .orElseThrow(() -> new UserNotFoundException("User not found!"));
        Rose rose = roseRepository.findById(dto.getRoseId())
            .orElseThrow(() -> new RoseNotFoundException(dto.getRoseId()));

        if (rose.getStock() < dto.getQuantity())
            throw new RuntimeException("Not enough stock! Available: " + rose.getStock());

        Order order = new Order();
        order.setUser(user);
        order.setRose(rose);
        order.setQuantity(dto.getQuantity());
        order.setTotalPrice(rose.getPrice() * dto.getQuantity());
        order.setOccasion(dto.getOccasion());
        order.setDeliveryDate(dto.getDeliveryDate());
        order.setStatus("PENDING");

        // reduce stock
        rose.setStock(rose.getStock() - dto.getQuantity());
        roseRepository.save(rose);

        return toDTO(orderRepository.save(order));
    }

    @Override
    public List<OrderResponseDTO> getAllOrders() {
        return orderRepository.findAll()
            .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<OrderResponseDTO> getMyOrders(Long userId) {
        return orderRepository.findByUserId(userId)
            .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public OrderResponseDTO updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found!"));
        order.setStatus(status);
        return toDTO(orderRepository.save(order));
    }

    @Override
    public void cancelOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found!"));
        // restore stock
        Rose rose = order.getRose();
        rose.setStock(rose.getStock() + order.getQuantity());
        roseRepository.save(rose);
        order.setStatus("CANCELLED");
        orderRepository.save(order);
    }
}