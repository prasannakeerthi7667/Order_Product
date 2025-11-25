package com.project.simplewebapp.serviceTests;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.project.simplewebapp.dto.ProductDTO;
import com.project.simplewebapp.entity.ProductEntity;
import com.project.simplewebapp.exception.ResourceAlreadyExistsException;
import com.project.simplewebapp.exception.ResourceNotFoundException;
import com.project.simplewebapp.repository.ProductRepository;
import com.project.simplewebapp.service.ProductService;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {


    @Mock
    private ProductRepository productRepository;


    @InjectMocks
    private ProductService productService;


    @Test
    public void getAllProducts_ShouldReturnAllProducts() {

    ProductEntity p1 = new ProductEntity();
    p1.setProductId(1);
    p1.setName("Laptop");

    ProductEntity p2 = new ProductEntity();
    p2.setProductId(2);
    p2.setName("Mobile");

    List<ProductEntity> mockProducts = Arrays.asList(p1, p2);

    when(productRepository.findAll()).thenReturn(mockProducts);

    List<ProductEntity> result = productService.getAllProducts();

    assertEquals(2, result.size());
    assertEquals("Laptop", result.get(0).getName());
    assertEquals("Mobile", result.get(1).getName());

    verify(productRepository, times(1)).findAll();
}

    
    @Test
    public void getProductById_IfIdExists(){

        ProductEntity mockProduct=new ProductEntity();
        mockProduct.setProductId(1);

        when(productRepository.findById(1)).thenReturn(Optional.of(mockProduct));

        ProductEntity result = productService.getProductById(1);

        assertNotNull(result);
        assertEquals(1,result.getProductId());
    }

    @Test
    public void getProductById_IfIdNotExists(){

        ProductEntity mockProduct=new ProductEntity();
        mockProduct.setProductId(1);

        when(productRepository.findById(1)).thenReturn(Optional.empty());
        
        assertThrows(ResourceNotFoundException.class,  () -> {
        productService.getProductById(1);

    });

        verify(productRepository, times(1)).findById(1);


    }

    @Test
    public void addProduct_WhenProductDoesntExists(){
        ProductDTO productdto=new ProductDTO();
        productdto.setName("Laptop");
        productdto.setPrice(100000.00);

        when(productRepository.existsProductByName(productdto.getName())).thenReturn(false);

        String result=productService.addProduct(productdto);

        assertEquals("product is saved successfully",result);

        verify(productRepository, times(1)).save(any(ProductEntity.class));

    }

    @Test
    public void addProduct_WhenProductExists() {
   
    ProductDTO productdto = new ProductDTO();
    productdto.setName("Laptop");
    productdto.setPrice(100000.00);

    when(productRepository.existsProductByName("Laptop")).thenReturn(true);

    assertThrows(ResourceAlreadyExistsException.class, () -> {
        productService.addProduct(productdto);
    });

    verify(productRepository, never()).save(any(ProductEntity.class));
    }

    @Test
    public void updateProduct_WhenProductExists() {
    
    ProductDTO dto = new ProductDTO();
    dto.setName("Updated Laptop");
    dto.setPrice(75000.0);

    ProductEntity existingProduct = new ProductEntity();
    existingProduct.setProductId(1);
    existingProduct.setName("Old Laptop");
    existingProduct.setPriceRange(60000.0);

    when(productRepository.findById(1)).thenReturn(Optional.of(existingProduct));
    when(productRepository.save(any(ProductEntity.class))).thenReturn(existingProduct);

    ProductEntity result = productService.updateProduct(dto, 1);

    assertNotNull(result);
    assertEquals("Updated Laptop", result.getName());
    assertEquals(75000.0, result.getPriceRange());

    verify(productRepository, times(1)).findById(1);
    verify(productRepository, times(1)).save(existingProduct);
}

    @Test
    public void updateProduct_WhenProductDoesNotExist() {
   
    ProductDTO dto = new ProductDTO();
    dto.setName("Laptop");
    dto.setPrice(60000.0);

    when(productRepository.findById(1)).thenReturn(Optional.empty());

    assertThrows(ResourceNotFoundException.class, () -> {
        productService.updateProduct(dto, 1);
    });

    verify(productRepository, times(1)).findById(1);
    verify(productRepository, never()).save(any(ProductEntity.class));
}
   @Test
    public void deleteProduct_ShouldDeleteSuccessfully() {
   
    productService.deleteProduct(1);

    verify(productRepository, times(1)).deleteById(1);
}



   
}