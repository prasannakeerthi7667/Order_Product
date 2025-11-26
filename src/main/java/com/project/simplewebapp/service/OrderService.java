package com.project.simplewebapp.service;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.project.simplewebapp.dto.OrderAndItemsDTO;
import com.project.simplewebapp.dto.OrderDTO;
import com.project.simplewebapp.entity.OrderEntity;
import com.project.simplewebapp.entity.OrderItemEntity;
import com.project.simplewebapp.entity.ProductEntity;
import com.project.simplewebapp.exception.ResourceNotFoundException;
import com.project.simplewebapp.repository.OrderItemRepository;
import com.project.simplewebapp.repository.OrderRepository;
import com.project.simplewebapp.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productRepository;


    public List<OrderAndItemsDTO> getAllOrders() {
        List<OrderAndItemsDTO> orderAndItemsDTOs = new ArrayList<>();
        List<OrderEntity> orderEntities = orderRepository.findAll();

        orderEntities.forEach(orderEntity -> {
            OrderAndItemsDTO orderAndItemsDTO = new OrderAndItemsDTO();
            orderAndItemsDTO.setOrderDetails(orderEntity);

            List<OrderItemEntity> orderItemEntities =
                    orderItemRepository.findAllByOrder_OrderId(orderEntity.getOrderId());

            orderAndItemsDTO.setOrderItemsDetails(orderItemEntities);
            orderAndItemsDTOs.add(orderAndItemsDTO);
        });

        return orderAndItemsDTOs;
    }

    
    public OrderAndItemsDTO getOrderByOrderId(Integer orderId) {
        Optional<OrderEntity> optionalOrder = orderRepository.findById(orderId);
        if (optionalOrder.isPresent()) {
            OrderAndItemsDTO orderAndItemsDTO = new OrderAndItemsDTO();
            orderAndItemsDTO.setOrderDetails(optionalOrder.get());

            List<OrderItemEntity> orderItemEntities =
                    orderItemRepository.findAllByOrder_OrderId(orderId);

            orderAndItemsDTO.setOrderItemsDetails(orderItemEntities);
            return orderAndItemsDTO;
        } else {
            throw new ResourceNotFoundException("Order not found with id: " + orderId);
        }
    }

 
    public void placeOrder(OrderDTO orderDTO) {
        List<Integer> productIds = orderDTO.getProductIds();
        List<ProductEntity> products = productRepository.findAllById(productIds);

    
        Set<Integer> foundIds = products.stream()
                .map(ProductEntity::getProductId)
                .collect(Collectors.toSet());

        List<Integer> invalidProductIds = productIds.stream()
                .filter(id -> !foundIds.contains(id))
                .collect(Collectors.toList());

        if (!invalidProductIds.isEmpty()) {
            throw new ResourceNotFoundException(
                    String.format("Product(s) not found: %s", invalidProductIds));
        }

        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setOrderedDate(OffsetDateTime.now());
        orderEntity.setStatus(orderDTO.getStatus());
        OrderEntity savedOrder = orderRepository.save(orderEntity);

        List<OrderItemEntity> orderItems = products.stream()
                .map(product -> {
                    OrderItemEntity item = new OrderItemEntity();
                    item.setOrder(savedOrder);        
                    item.setPrice(product.getPriceRange());
                    return item;
                })
                .collect(Collectors.toList());

       
        double totalAmount = orderItems.stream()
                .mapToDouble(OrderItemEntity::getPrice)
                .sum();
        savedOrder.setTotalAmount(totalAmount);
        orderRepository.save(savedOrder);

       
        orderItemRepository.saveAll(orderItems);
    }

    
    @Transactional
    public void deleteOrder(int orderId) {
        orderItemRepository.deleteAllByOrder_OrderId(orderId);
        orderRepository.deleteById(orderId);
    }
}
