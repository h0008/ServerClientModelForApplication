package com.example.productmanagement.controller;

import com.example.productmanagement.dto.ProductDTO;
import com.example.productmanagement.response.ApiResponse;
import com.example.productmanagement.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductDTO>>> getAllProducts() {
        List<ProductDTO> products = productService.getAllProducts();
        ApiResponse<List<ProductDTO>> response = ApiResponse.success(
                "Products retrieved successfully",
                products
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductDTO>> getProductById(@PathVariable Integer id) {
        ProductDTO product = productService.getProductById(id);
        ApiResponse<ProductDTO> response = ApiResponse.success(
                "Product retrieved successfully",
                product
        );
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProductDTO>> createProduct(@RequestBody ProductDTO productDTO) {
        ProductDTO createdProduct = productService.createProduct(productDTO);
        ApiResponse<ProductDTO> response = ApiResponse.created(
                "Product created successfully",
                createdProduct
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductDTO>> updateProduct(
            @PathVariable Integer id,
            @RequestBody ProductDTO productDTO) {
        ProductDTO updatedProduct = productService.updateProduct(id, productDTO);
        ApiResponse<ProductDTO> response = ApiResponse.success(
                "Product updated successfully",
                updatedProduct
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable Integer id) {
        productService.deleteProduct(id);
        ApiResponse<Void> response = ApiResponse.success(
                "Product deleted successfully",
                null
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search/name")
    public ResponseEntity<ApiResponse<List<ProductDTO>>> searchByName(@RequestParam String name) {
        List<ProductDTO> products = productService.searchProductsByName(name);
        ApiResponse<List<ProductDTO>> response = ApiResponse.success(
                "Products found by name",
                products
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search/price")
    public ResponseEntity<ApiResponse<List<ProductDTO>>> searchByPriceRange(
            @RequestParam Double minPrice,
            @RequestParam Double maxPrice) {
        List<ProductDTO> products = productService.searchProductsByPriceRange(minPrice, maxPrice);
        ApiResponse<List<ProductDTO>> response = ApiResponse.success(
                "Products found by price range",
                products
        );
        return ResponseEntity.ok(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleException(Exception ex) {
        ApiResponse<Void> response = ApiResponse.error(
                500,
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
