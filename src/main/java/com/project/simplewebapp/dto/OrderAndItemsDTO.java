package com.project.simplewebapp.dto;

import java.util.List;

import com.project.simplewebapp.entity.OrderEntity;
import com.project.simplewebapp.entity.OrderItemEntity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderAndItemsDTO {

    private OrderEntity orderDetails;

    private List<OrderItemEntity> orderItemsDetails;
    
}
