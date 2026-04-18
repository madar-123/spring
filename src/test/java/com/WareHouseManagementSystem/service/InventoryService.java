package com.WareHouseManagementSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.WareHouseManagementSystem.entity.InventoryItem;
import com.WareHouseManagementSystem.entity.Product;
import com.WareHouseManagementSystem.entity.StorageBin;
import com.WareHouseManagementSystem.repository.InventoryItemRepository;
import com.WareHouseManagementSystem.repository.ProductRepository;
import com.WareHouseManagementSystem.repository.StorageBinRepository;

@Service
public class InventoryService {

    @Autowired
    private InventoryItemRepository inventoryRepo;

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private StorageBinRepository binRepo;

    @Transactional
    public InventoryItem updateStock(Long productId, Long binId, int quantityChange) {

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        StorageBin bin = binRepo.findById(binId)
                .orElseThrow(() -> new RuntimeException("Bin not found"));

        InventoryItem item = inventoryRepo
                .findByProductAndStorageBin(product, bin)
                .orElse(null);;

        // ✅ FIX: create if not exists
        if (item == null) {
            item = new InventoryItem();
            item.setProduct(product);
            item.setStorageBin(bin);
            item.setQuantity(0);
        }

        int newQty = item.getQuantity() + quantityChange;

        if (newQty < 0) {
            throw new RuntimeException("Insufficient stock");
        }

        item.setQuantity(newQty);

        return inventoryRepo.save(item);
    }
}