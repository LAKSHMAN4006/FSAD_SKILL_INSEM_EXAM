package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.service.SupplierOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/supplierorder")
public class SupplierOrderController {

    @Autowired
    private SupplierOrderService supplierOrderService;

    // ============================================================
    // POST - Add SupplierOrder
    // URL: POST http://localhost:8080/api/supplierorder/add
    // Body: JSON with all SupplierOrder fields
    // ============================================================
    @PostMapping("/add")
    public ResponseEntity<String> addSupplierOrder(@RequestBody SupplierOrder supplierOrder) {
        try {
            String response = supplierOrderService.addSupplierOrder(supplierOrder);
            if (response.startsWith("Error")) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to add Supplier Order: " + e.getMessage());
        }
    }

    // ============================================================
    // GET - Retrieve All SupplierOrders
    // URL: GET http://localhost:8080/api/supplierorder/all
    // ============================================================
    @GetMapping("/all")
    public ResponseEntity<List<SupplierOrder>> getAllSupplierOrders() {
        try {
            List<SupplierOrder> orders = supplierOrderService.getAllSupplierOrders();
            return ResponseEntity.status(HttpStatus.OK).body(orders);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
}
