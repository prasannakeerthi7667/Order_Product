package com.project.simplewebapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.simplewebapp.dto.ProductDTO;
import com.project.simplewebapp.entity.ProductEntity;
import com.project.simplewebapp.service.ProductService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;


    @GetMapping
    public ResponseEntity<List<ProductEntity>>getAllProducts(){
        log.info("Fetching all products");
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ProductEntity> getProductById(@PathVariable int productId){
         log.info("Fetching product with id: {}", productId);
        return ResponseEntity.ok(productService.getProductById(productId));
    }

    @PostMapping
    public  ResponseEntity<String> addProduct(@Valid @RequestBody ProductDTO productdto){
        log.info("Adding new product: {}", productdto.getName());
        productService.addProduct(productdto);
        return ResponseEntity.status(HttpStatus.CREATED).body("product created successfully.");
    }

    @PutMapping("/{productId}")
    public ResponseEntity<String> updateProduct(@Valid @RequestBody ProductDTO productdto,@PathVariable int productId){
        log.info("Updating product with id: {}", productId);
        productService.updateProduct(productdto, productId);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("product updated successfully.");
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable int productId){
        log.info("Deleting product with id: {}", productId);
        productService.deleteProduct(productId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("product deleted successfully.");
    }
    
}



   