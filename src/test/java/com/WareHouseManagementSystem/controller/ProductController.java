package com.WareHouseManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.WareHouseManagementSystem.entity.InventoryItem;
import com.WareHouseManagementSystem.entity.Product;
import com.WareHouseManagementSystem.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping("/api/products")
    public Product create(@RequestBody Product product) {
        return service.save(product);
    }

    @GetMapping("/api/products")
    public List<Product> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted Successfully";
    }
    @PutMapping("/update")
    public InventoryItem updateStock(
            @RequestParam Long productId,
            @RequestParam Long binId,
            @RequestParam int quantityChange) {

        return service.updateStock(productId, binId, quantityChange);
    }
}
