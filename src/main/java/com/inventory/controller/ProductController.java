package com.inventory.controller;

import com.inventory.entity.Product;
import com.inventory.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
@CrossOrigin
public class ProductController {

    @Autowired
    private ProductService service;

    // Add
    @PostMapping
    public Product add(@RequestBody Product p) {
        return service.save(p);
    }

    // View
    @GetMapping
    public List<Product> getAll() {
        return service.getAll();
    }

    // Delete
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "Deleted";
    }
}