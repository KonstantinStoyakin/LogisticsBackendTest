package com.logitrack.controller;

import com.logitrack.entity.Trip;
import com.logitrack.service.TripService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/monitoring")
@RequiredArgsConstructor
public class MonitoringController {
    
    private final TripService tripService;
    
    @GetMapping("/active")
    public ResponseEntity<List<Trip>> getActiveTrips() {
        return ResponseEntity.ok(tripService.getActiveTrips());
    }
    
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        List<Trip> activeTrips = tripService.getActiveTrips();
        
        Map<String, Object> stats = Map.of(
            "activeTrips", activeTrips.size(),
            "inTransit", activeTrips.stream().filter(t -> t.getStatus() == Trip.TripStatus.in_transit).count(),
            "loading", activeTrips.stream().filter(t -> t.getStatus() == Trip.TripStatus.loading).count(),
            "unloading", activeTrips.stream().filter(t -> t.getStatus() == Trip.TripStatus.unloading).count()
        );
        
        return ResponseEntity.ok(stats);
    }
}
