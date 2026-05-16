package com.logitrack.repository;

import com.logitrack.entity.WarehousePallet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WarehousePalletRepository extends JpaRepository<WarehousePallet, String> {
    List<WarehousePallet> findByDestinationLocationId(String locationId);
    List<WarehousePallet> findByStatus(String status);
}
