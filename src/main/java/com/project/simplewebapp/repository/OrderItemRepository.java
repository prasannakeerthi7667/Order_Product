package com.project.simplewebapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.simplewebapp.entity.OrderItemEntity;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItemEntity, Integer> {

    List<OrderItemEntity> findAllByOrder_OrderId(Integer orderId);

    void deleteAllByOrder_OrderId(int orderId);
}
