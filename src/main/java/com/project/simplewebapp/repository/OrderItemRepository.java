package com.project.simplewebapp.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.project.simplewebapp.entity.OrderItemEntity;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItemEntity,Integer> {

    @Modifying
    @Query("delete from OrderItemEntity OIE where OIE.orderId= :orderId")
    public void deleteAllByOrderId(int orderId);

    @Query("select OIE from OrderItemEntity OIE where orderId= :orderId")
    List<OrderItemEntity> findAllByOrderId(Integer orderId);

}
