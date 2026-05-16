package com.logitrack.controller;

import com.logitrack.entity.Trip;
import com.logitrack.entity.TripStop;
import com.logitrack.service.TripService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trips")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class TripController {
    
    private final TripService tripService;
    
    @GetMapping
    public ResponseEntity<List<Trip>> getAllTrips(
            @RequestParam(required = false) String driverId,
            @RequestParam(required = false) String status) {
        
        if (driverId != null) {
            return ResponseEntity.ok(tripService.getTripsByDriver(driverId));
        }
        
        if ("active".equals(status)) {
            return ResponseEntity.ok(tripService.getActiveTrips());
        }
        
        return ResponseEntity.ok(tripService.getAllTrips());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Trip> getTrip(@PathVariable String id) {
        return ResponseEntity.ok(tripService.getTripById(id));
    }
    
    @PostMapping
    public ResponseEntity<Trip> createTrip(@RequestBody Trip trip) {
        return ResponseEntity.ok(tripService.createTrip(trip));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Trip> updateTrip(@PathVariable String id, @RequestBody Trip trip) {
        return ResponseEntity.ok(tripService.updateTrip(id, trip));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrip(@PathVariable String id) {
        tripService.deleteTrip(id);
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/{id}/start-loading")
    public ResponseEntity<Trip> startLoading(@PathVariable String id) {
        return ResponseEntity.ok(tripService.startLoading(id));
    }
    
    @PostMapping("/{id}/complete-loading")
    public ResponseEntity<Trip> completeLoading(@PathVariable String id) {
        return ResponseEntity.ok(tripService.completeLoading(id));
    }
    
    @PostMapping("/{id}/start")
    public ResponseEntity<Trip> startTrip(@PathVariable String id) {
        return ResponseEntity.ok(tripService.startTrip(id));
    }
    
    @PostMapping("/{id}/complete")
    public ResponseEntity<Trip> completeTrip(@PathVariable String id) {
        return ResponseEntity.ok(tripService.completeTrip(id));
    }
    
    // Работа с остановками
    @GetMapping("/{tripId}/stops")
    public ResponseEntity<List<TripStop>> getStops(@PathVariable String tripId) {
        Trip trip = tripService.getTripById(tripId);
        return ResponseEntity.ok(trip.getStops());
    }
    
    @PutMapping("/{tripId}/stops/{stopId}")
    public ResponseEntity<TripStop> updateStop(
            @PathVariable String tripId,
            @PathVariable String stopId,
            @RequestBody TripStop stop) {
        stop.setId(stopId);
        return ResponseEntity.ok(stop);
    }
    
    @PostMapping("/{tripId}/stops/{stopId}/arrive")
    public ResponseEntity<TripStop> arriveAtStop(
            @PathVariable String tripId,
            @PathVariable String stopId) {
        return ResponseEntity.ok(tripService.arriveAtStop(tripId, stopId));
    }
    
    @PostMapping("/{tripId}/stops/{stopId}/complete")
    public ResponseEntity<TripStop> completeStop(
            @PathVariable String tripId,
            @PathVariable String stopId) {
        return ResponseEntity.ok(tripService.completeStop(tripId, stopId));
    }
    
    // Работа с паллетами
    @PostMapping("/{tripId}/pallets/{palletId}/load")
    public ResponseEntity<Trip> loadPallet(
            @PathVariable String tripId,
            @PathVariable String palletId) {
        return ResponseEntity.ok(tripService.loadPallet(tripId, palletId));
    }
    
    @PostMapping("/{tripId}/pallets/{palletId}/unload")
    public ResponseEntity<Trip> unloadPallet(
            @PathVariable String tripId,
            @PathVariable String palletId) {
        return ResponseEntity.ok(tripService.unloadPallet(tripId, palletId));
    }
}
