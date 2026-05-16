package com.logitrack.service;

import com.logitrack.entity.*;
import com.logitrack.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TripService {
    
    private final TripRepository tripRepository;
    private final VehicleRepository vehicleRepository;
    
    public List<Trip> getAllTrips() {
        return tripRepository.findAll();
    }
    
    public Trip getTripById(String id) {
        return tripRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Рейс не найден"));
    }
    
    @Transactional
    public Trip createTrip(Trip trip) {
        // 1. Генерируем ID для рейса
        trip.setId("TRK-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase());
        trip.setStatus(Trip.TripStatus.loading);
        trip.setCreatedAt(LocalDateTime.now());
        trip.setCurrentStopIndex(0);
        
        // 2. Создаем остановки с явным ID ДО сохранения
        List<TripStop> stops = new ArrayList<>();
        if (trip.getDestinationLocationIds() != null) {
            for (String destId : trip.getDestinationLocationIds()) {
                TripStop stop = new TripStop();
                stop.setId(UUID.randomUUID().toString());
                stop.setTrip(trip);
                stop.setLocationId(destId);
                stop.setStatus(TripStop.StopStatus.pending);
                stop.setPalletsToDeliver(new ArrayList<>());
                stop.setPalletsDelivered(new ArrayList<>());
                stops.add(stop);
            }
        }
        trip.setStops(stops);
        
        // 3. Привязываем паллеты к рейсу с явным ID
        if (trip.getPallets() != null) {
            for (PalletPlace pallet : trip.getPallets()) {
                pallet.setId("P-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase());
                pallet.setTrip(trip);
                pallet.setIsLoaded(false);
                pallet.setIsDelivered(false);
                // Убеждаемся что items не null
                if (pallet.getItems() == null) {
                    pallet.setItems(new ArrayList<>());
                }
            }
        }
        
        // 4. Обновляем статус транспорта
        if (trip.getVehicle() != null) {
            Vehicle vehicle = vehicleRepository.findById(trip.getVehicle().getId())
                .orElseThrow(() -> new RuntimeException("Транспорт не найден"));
            vehicle.setStatus("busy");
            vehicleRepository.save(vehicle);
            trip.setVehicle(vehicle);
        }
        
        // 5. Сохраняем всё одной транзакцией (каскады сами сохранят stops и pallets)
        return tripRepository.save(trip);
    }
    
    @Transactional
    public Trip updateTrip(String id, Trip updatedTrip) {
        Trip trip = getTripById(id);
        if (updatedTrip.getTotalDistance() != null) trip.setTotalDistance(updatedTrip.getTotalDistance());
        if (updatedTrip.getFuelPrice() != null) trip.setFuelPrice(updatedTrip.getFuelPrice());
        if (updatedTrip.getTollCost() != null) trip.setTollCost(updatedTrip.getTollCost());
        if (updatedTrip.getCostEstimate() != null) trip.setCostEstimate(updatedTrip.getCostEstimate());
        return tripRepository.save(trip);
    }
    
    @Transactional
    public Trip startLoading(String tripId) {
        Trip trip = getTripById(tripId);
        trip.setStatus(Trip.TripStatus.loading);
        return tripRepository.save(trip);
    }
    
    @Transactional
    public Trip completeLoading(String tripId) {
        Trip trip = getTripById(tripId);
        trip.setStatus(Trip.TripStatus.in_transit);
        trip.setStartedAt(LocalDateTime.now());
        return tripRepository.save(trip);
    }
    
    @Transactional
    public Trip startTrip(String tripId) {
        Trip trip = getTripById(tripId);
        trip.setStatus(Trip.TripStatus.in_transit);
        trip.setStartedAt(LocalDateTime.now());
        return tripRepository.save(trip);
    }
    
    @Transactional
    public Trip completeTrip(String tripId) {
        Trip trip = getTripById(tripId);
        trip.setStatus(Trip.TripStatus.completed);
        trip.setCompletedAt(LocalDateTime.now());
        
        if (trip.getVehicle() != null) {
            Vehicle vehicle = trip.getVehicle();
            vehicle.setStatus("free");
            vehicleRepository.save(vehicle);
        }
        
        return tripRepository.save(trip);
    }
    
    @Transactional
    public Trip loadPallet(String tripId, String palletId) {
        Trip trip = getTripById(tripId);
        trip.getPallets().stream()
            .filter(p -> p.getId().equals(palletId))
            .findFirst()
            .ifPresent(p -> p.setIsLoaded(true));
        return tripRepository.save(trip);
    }
    
    @Transactional
    public Trip unloadPallet(String tripId, String palletId) {
        Trip trip = getTripById(tripId);
        trip.getPallets().stream()
            .filter(p -> p.getId().equals(palletId))
            .findFirst()
            .ifPresent(p -> p.setIsDelivered(true));
        return tripRepository.save(trip);
    }
    
    @Transactional
    public TripStop arriveAtStop(String tripId, String stopId) {
        Trip trip = getTripById(tripId);
        TripStop stop = trip.getStops().stream()
            .filter(s -> s.getId().equals(stopId))
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Остановка не найдена"));
        
        stop.setStatus(TripStop.StopStatus.arrived);
        stop.setArrivedAt(LocalDateTime.now());
        tripRepository.save(trip);
        return stop;
    }
    
    @Transactional
    public TripStop completeStop(String tripId, String stopId) {
        Trip trip = getTripById(tripId);
        TripStop stop = trip.getStops().stream()
            .filter(s -> s.getId().equals(stopId))
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Остановка не найдена"));
        
        stop.setStatus(TripStop.StopStatus.completed);
        stop.setCompletedAt(LocalDateTime.now());
        
        int currentIndex = trip.getStops().indexOf(stop);
        if (currentIndex < trip.getStops().size() - 1) {
            trip.setCurrentStopIndex(currentIndex + 1);
        }
        
        tripRepository.save(trip);
        return stop;
    }
    
    public List<Trip> getActiveTrips() {
        return tripRepository.findActiveTrips();
    }
    
    public List<Trip> getTripsByDriver(String driverId) {
        return tripRepository.findByDriverId(driverId);
    }
    
    @Transactional
    public void deleteTrip(String id) {
        Trip trip = getTripById(id);
        if (trip.getVehicle() != null) {
            Vehicle vehicle = trip.getVehicle();
            vehicle.setStatus("free");
            vehicleRepository.save(vehicle);
        }
        tripRepository.delete(trip);
    }
}
