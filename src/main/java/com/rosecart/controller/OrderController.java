package com.rosecart.controller;

import com.rosecart.dto.ApiResponseDTO;
import com.rosecart.dto.OrderDTO;
import com.rosecart.service.OrderServiceI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderServiceI orderService;

    @PostMapping("/place")
    public ApiResponseDTO placeOrder(@RequestBody OrderDTO dto) {
        return ApiResponseDTO.success(
            "Order placed!", orderService.placeOrder(dto));
    }

    @GetMapping("/all")
    public ApiResponseDTO getAllOrders() {
        return ApiResponseDTO.success(
            "All orders!", orderService.getAllOrders());
    }

    @GetMapping("/my/{userId}")
    public ApiResponseDTO getMyOrders(@PathVariable Long userId) {
        return ApiResponseDTO.success(
            "My orders!", orderService.getMyOrders(userId));
    }

    @PutMapping("/status/{orderId}")
    public ApiResponseDTO updateStatus(
            @PathVariable Long orderId,
            @RequestParam String status) {
        return ApiResponseDTO.success(
            "Status updated!",
            orderService.updateOrderStatus(orderId, status));
    }

    @DeleteMapping("/cancel/{orderId}")
    public ApiResponseDTO cancelOrder(@PathVariable Long orderId) {
        orderService.cancelOrder(orderId);
        return ApiResponseDTO.success("Order cancelled!", null);
    }
}