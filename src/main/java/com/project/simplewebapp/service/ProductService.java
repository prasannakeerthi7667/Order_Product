package com.project.simplewebapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.simplewebapp.dto.ProductDTO;
import com.project.simplewebapp.entity.ProductEntity;
import com.project.simplewebapp.exception.ResourceAlreadyExistsException;
import com.project.simplewebapp.exception.ResourceNotFoundException;
import com.project.simplewebapp.repository.ProductRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<ProductEntity> getAllProducts() {
        log.info("Fetching all products");
        return productRepository.findAll();
    }

    public ProductEntity getProductById(final int id) {
        log.info("Fetching product with id: {}", id);
        Optional<ProductEntity> optionalProduct = productRepository.findById(id);
        if (optionalProduct.isPresent()) {
            log.info("Product found with id: {}", id);
            ProductEntity product = optionalProduct.get();
            return product;
        } else {
            log.error("Product not found with id: {}", id);
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
    }

    public String addProduct(final ProductDTO productdto) {
        log.info("Adding product with name: {}", productdto.getName());
        if (productRepository.existsProductByName(productdto.getName())) {
            log.error("Product already exists with name: {}", productdto.getName());
            throw new ResourceAlreadyExistsException("Product already exists with name: " + productdto.getName());
        } else {
            log.info("Product added with name: {}", productdto.getName());
            ProductEntity product = new ProductEntity();
            product.setName(productdto.getName());
            product.setPriceRange(productdto.getPrice());
            productRepository.save(product);
            return "product is saved successfully";
        }
    }

    public ProductEntity updateProduct(final ProductDTO productdto, final int id) {
        Optional<ProductEntity> optionalProduct = productRepository.findById(id);
        if (optionalProduct.isPresent()) {
            log.info("Updating product with id: {}", id);
            ProductEntity existingProduct = optionalProduct.get();
            existingProduct.setName(productdto.getName());
            existingProduct.setPriceRange(productdto.getPrice());
            return productRepository.save(existingProduct);
        } else {
            log.error("Product not found with id: {}", id);
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
    }

    public void deleteProduct(int id) {
        log.info("Deleting product with id: {}", id);
        productRepository.deleteById(id);
    }

}
