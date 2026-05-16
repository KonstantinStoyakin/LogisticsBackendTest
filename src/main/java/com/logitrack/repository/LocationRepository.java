package com.logitrack.repository;

import com.logitrack.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface LocationRepository extends JpaRepository<Location, String> {
    @Query("SELECT l FROM Location l WHERE LOWER(l.city) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(l.address) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Location> search(String query);
}
