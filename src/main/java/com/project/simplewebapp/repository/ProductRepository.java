package com.project.simplewebapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.project.simplewebapp.entity.ProductEntity;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {

    @Query("select count(p) > 0 from ProductEntity p where p.name = :name")
    boolean existsProductByName(String name);
    
}