package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.repository.SupplierOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierOrderServiceImpl implements SupplierOrderService {

    @Autowired
    private SupplierOrderRepository supplierOrderRepository;

    // ============================================================
    // POST - Add SupplierOrder
    // ============================================================
    @Override
    public String addSupplierOrder(SupplierOrder supplierOrder) {
        // Validate that Supplier Order ID is not null / zero
        if (supplierOrder.getSupplierOrderId() == 0) {
            return "Error: Supplier Order ID must be provided manually and cannot be null or zero.";
        }

        // Check if ID already exists
        if (supplierOrderRepository.existsById(supplierOrder.getSupplierOrderId())) {
            return "Error: Supplier Order with ID " + supplierOrder.getSupplierOrderId() + " already exists.";
        }

        supplierOrderRepository.save(supplierOrder);
        return "Supplier Order Added Successfully with ID: " + supplierOrder.getSupplierOrderId();
    }

    // ============================================================
    // GET - Retrieve All SupplierOrders
    // ============================================================
    @Override
    public List<SupplierOrder> getAllSupplierOrders() {
        return supplierOrderRepository.findAll();
    }
}
