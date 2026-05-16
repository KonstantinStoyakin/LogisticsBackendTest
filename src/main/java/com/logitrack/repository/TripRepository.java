package com.logitrack.repository;

import com.logitrack.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface TripRepository extends JpaRepository<Trip, String> {
    List<Trip> findByDriverId(String driverId);
    
    @Query("SELECT t FROM Trip t WHERE t.status != 'completed'")
    List<Trip> findActiveTrips();
    
    List<Trip> findByStatus(String status);
}
