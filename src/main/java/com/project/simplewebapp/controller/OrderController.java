package com.project.simplewebapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.simplewebapp.dto.OrderAndItemsDTO;
import com.project.simplewebapp.dto.OrderDTO;
import com.project.simplewebapp.service.OrderService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public ResponseEntity<List<OrderAndItemsDTO>> getAllOrders(){
        return ResponseEntity.status(HttpStatus.OK).body(orderService.getAllOrders());
    }

    @GetMapping("/{orderId}")
    public OrderAndItemsDTO getOrderByOrderId(@PathVariable Integer orderId){
        return orderService.getOrderByOrderId(orderId);
    }
    
    @PostMapping
    public ResponseEntity<String> placeOrder(@Valid @RequestBody OrderDTO orderDTO){
        orderService.placeOrder(orderDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body("Order Placed Successfully.");
    }

    @DeleteMapping("/{orderId}")
    public ResponseEntity<String> deleteOrder(@PathVariable Integer orderId){
        orderService.deleteOrder(orderId);
        return ResponseEntity.ok().body("Order deleted Successfully");
    }
}


