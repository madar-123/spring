package com.WareHouseManagementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.WareHouseManagementSystem.entity.InventoryItem;
import com.WareHouseManagementSystem.entity.Product;
import com.WareHouseManagementSystem.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public Product save(Product product) {
        return repository.save(product);
    }

    public List<Product> getAll() {
        return repository.findAll();
    }

    public Product getById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

	public InventoryItem updateStock(Long productId, Long binId, int quantityChange) {
		// TODO Auto-generated method stub
		return null;
	}
}