package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.SupplierOrder;
import java.util.List;

public interface SupplierOrderService {

    // POST - Add a new SupplierOrder
    String addSupplierOrder(SupplierOrder supplierOrder);

    // GET - Retrieve all SupplierOrders
    List<SupplierOrder> getAllSupplierOrders();
}
