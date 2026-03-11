package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.model.SupplierOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierOrderRepository extends JpaRepository<SupplierOrder, Integer> {
    // JpaRepository provides built-in methods:
    // save(), findById(), findAll(), deleteById(), existsById(), etc.
}
