package com.ecommerce.backend.controller;

import com.ecommerce.backend.entity.Product;
import com.ecommerce.backend.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*") // Allow React app
public class ProductController {

    @Autowired
    private ProductService productService;

    // Secure this endpoint in real app, simplified here with a secret header check
    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@RequestBody Product product,
            @RequestHeader(value = "X-Admin-Secret", required = false) String secret) {
        if (!"mySecretKey123".equals(secret)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
        }
        return ResponseEntity.ok(productService.saveProduct(product));
    }

    @GetMapping("/all")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @GetMapping("/filter")
    public List<Product> filterBySize(@RequestParam String size) {
        return productService.getProductsBySize(size);
    }

    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam String q) {
        return productService.searchProducts(q);
    }
}
