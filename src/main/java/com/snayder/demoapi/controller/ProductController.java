package com.snayder.demoapi.controller;

import com.snayder.demoapi.model.Product;
import com.snayder.demoapi.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController                 // Es un controlador REST (responde JSON)
@RequestMapping("/api/products") // Ruta base
@CrossOrigin("*")               // Permite llamadas desde cualquier frontend
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // GET /api/products
    @GetMapping
    public List<Product> getAll() {
        return service.getAll();
    }

    // GET /api/products/{id}
    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return service.getById(id);
    }
    // POST /api/products
    @PostMapping
    public Product create(@RequestBody Product product) {
        return service.create(product);
    }
    // DELETE /api/products/{id}
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}

