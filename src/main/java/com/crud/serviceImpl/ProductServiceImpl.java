package com.crud.serviceImpl;

import com.crud.ProductRepository;
import com.crud.model.Product;
import com.crud.service.ProductService;
import com.crud.util.ResponseUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    private static final short SUCCESS_CODE = (short) HttpStatus.OK.value();

    /**
     * Get all products
     * API: GET /products
     */
    @Override
    public ResponseEntity<String> getAllProducts() {
        try {
            log.info("Fetching all products");

            List<Product> products = productRepository.findAll();

            log.info("Total products found: {}", products.size());

            Map<String, Object> data = new HashMap<>();
            data.put("products", products);
            data.put("count", products.size());

            return ResponseUtil.buildSuccessResponseForMap(true, data, SUCCESS_CODE);

        } catch (Exception ex) {
            log.error("Error while fetching all products", ex);
            throw new RuntimeException(ex);
        }
    }

    /**
     * Get product by ID
     * API: GET /products/{id}
     */
    @Override
    public ResponseEntity<String> getProductById(Long id) {
        try {
            log.info("Fetching product by id: {}", id);

            Optional<Product> productOpt = productRepository.findById(id);

            if (productOpt.isEmpty()) {
                log.warn("Product not found with id: {}", id);

                Map<String, Object> data = new HashMap<>();
                data.put("message", "Product not found with id: " + id);
                data.put("product", null);

                return ResponseUtil.buildSuccessResponseForMap(false, data, SUCCESS_CODE);
            }

            log.info("Product found with id: {}", id);

            Map<String, Object> data = new HashMap<>();
            data.put("product", productOpt.get());

            return ResponseUtil.buildSuccessResponseForMap(true, data, SUCCESS_CODE);

        } catch (Exception ex) {
            log.error("Error while fetching product by id: {}", id, ex);
            throw new RuntimeException(ex);
        }
    }

    /**
     * Create new product
     * API: POST /products
     */
    @Override
    public ResponseEntity<String> createProduct(Product product) {
        try {
            log.info("Creating new product");

            Product savedProduct = productRepository.save(product);

            log.info("Product created successfully with id: {}", savedProduct.getId());

            Map<String, Object> data = new HashMap<>();
            data.put("product", savedProduct);

            return ResponseUtil.buildSuccessResponseForMap(true, data, SUCCESS_CODE);

        } catch (Exception ex) {
            log.error("Error while creating product", ex);
            throw new RuntimeException(ex);
        }
    }

    /**
     * Update existing product (Partial Update)
     * API: PUT /products/{id}
     */
    @Override
    public ResponseEntity<String> updateProduct(Long id, Map<String, Object> product) {

        try {
            log.info("Updating product with id: {}", id);

            Optional<Product> existingOpt = productRepository.findById(id);

            if (existingOpt.isEmpty()) {
                log.warn("Product not found for update with id: {}", id);

                Map<String, Object> data = new HashMap<>();
                data.put("message", "Product not found with id: " + id);

                return ResponseUtil.buildSuccessResponseForMap(false, data, SUCCESS_CODE);
            }

            Product existing = existingOpt.get();

            if (product.containsKey("name")) {
                log.debug("Updating product name");
                existing.setName((String) product.get("name"));
            }

            if (product.containsKey("description")) {
                log.debug("Updating product description");
                existing.setDescription((String) product.get("description"));
            }

            if (product.containsKey("price")) {
                log.debug("Updating product price");
                existing.setPrice(new java.math.BigDecimal(product.get("price").toString()));
            }

            Product updatedProduct = productRepository.save(existing);

            log.info("Product updated successfully with id: {}", id);

            Map<String, Object> data = new HashMap<>();
            data.put("product", updatedProduct);

            return ResponseUtil.buildSuccessResponseForMap(true, data, SUCCESS_CODE);

        } catch (Exception ex) {
            log.error("Error while updating product with id: {}", id, ex);
            throw new RuntimeException(ex);
        }
    }

    /**
     * Delete product by ID
     * API: DELETE /products/{id}
     */
    @Override
    public ResponseEntity<String> deleteProduct(Long id) {
        try {
            log.info("Deleting product with id: {}", id);

            Optional<Product> productOpt = productRepository.findById(id);

            if (productOpt.isEmpty()) {
                log.warn("Product not found for deletion with id: {}", id);

                Map<String, Object> data = new HashMap<>();
                data.put("message", "Product not found with id: " + id);

                return ResponseUtil.buildSuccessResponseForMap(false, data, SUCCESS_CODE);
            }

            productRepository.deleteById(id);

            log.info("Product deleted successfully with id: {}", id);

            Map<String, Object> data = new HashMap<>();
            data.put("message", "Product deleted successfully");
            data.put("deletedId", id);

            return ResponseUtil.buildSuccessResponseForMap(true, data, SUCCESS_CODE);

        } catch (Exception ex) {
            log.error("Error while deleting product with id: {}", id, ex);
            throw new RuntimeException(ex);
        }
    }
}
