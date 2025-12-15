package com.crud.service;

import com.crud.model.Product;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

public interface ProductService {

    ResponseEntity<String> getAllProducts();

    ResponseEntity<String> getProductById(Long id);

    ResponseEntity<String> createProduct(Product product);

    ResponseEntity<String> updateProduct(Long id, Map<String,Object> product);

    ResponseEntity<String> deleteProduct(Long id);

}
