package com.logitrack.config;

import com.logitrack.entity.*;
import com.logitrack.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final UserRepository userRepository;
    private final VehicleRepository vehicleRepository;
    private final LocationRepository locationRepository;
    private final ProductRepository productRepository;
    private final PriceReferenceRepository priceRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Override
    @Transactional
    public void run(String... args) {
        // Проверяем, есть ли уже данные
        if (userRepository.count() > 0) {
            return;
        }
        
        try {
            // Создаем пользователей
            createUser("1", "Иванов Иван Иванович", "driver", "123", "driver");
            createUser("2", "Петров Петр Петрович", "driver2", "123", "driver");
            createUser("3", "Администраторов Админ Админович", "admin", "123", "admin");
            createUser("4", "Кладовщиков Склад Складович", "warehouse", "123", "warehouse");
            
            // Создаем транспорт
            createVehicle("v1", "ГАЗ", "ГАЗель NEXT", "А123БВ 77", 2000, 12.0, 12.0);
            createVehicle("v2", "Ford", "Transit", "В456ГД 77", 1800, 10.0, 10.0);
            createVehicle("v3", "Mercedes-Benz", "Sprinter", "Е789ЖЗ 77", 2500, 15.0, 14.0);
            
            // Создаем локации
            createLocation("loc1", "Москва", "ул. Ленина, 15, склад №3");
            createLocation("loc2", "Тула", "пр. Ленина, 45, ТЦ \"Рио\"");
            createLocation("loc3", "Орел", "ул. Московская, 67");
            createLocation("loc4", "Елец", "ул. Коммунаров, 12");
            createLocation("loc5", "Санкт-Петербург", "Невский пр., 100, склад А");
            
            // Создаем товары
            createProduct("prod1", "Суетология - игры", "SKU-001", "коробка", 15.0, "Игры");
            createProduct("prod2", "Пакеты ПСБ", "SKU-002", "упаковка", 0.5, "Упаковка");
            createProduct("prod3", "Журналы", "SKU-003", "шт", 0.2, "Полиграфия");
            createProduct("prod4", "Канцтовары набор", "SKU-004", "набор", 2.0, "Канцелярия");
            createProduct("prod5", "Бумага А4", "SKU-005", "пачка", 2.5, "Полиграфия");
            
            // Создаем цены
            createPrice("price1", "Дизельное топливо", "fuel", 55.50, "₽/л", "Цена за литр дизельного топлива");
            createPrice("price2", "Бензин АИ-92", "fuel", 48.20, "₽/л", "Цена за литр бензина АИ-92");
            createPrice("price3", "Платный участок М4 Дон", "toll", 250.0, "₽", "Стоимость проезда по платному участку М4");
            
            System.out.println("✅ Тестовые данные успешно загружены!");
        } catch (Exception e) {
            System.err.println("❌ Ошибка при загрузке тестовых данных: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void createUser(String id, String fullName, String login, String password, String role) {
        if (userRepository.existsById(id)) return;
        User user = new User();
        user.setId(id);
        user.setFullName(fullName);
        user.setLogin(login);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(User.UserRole.valueOf(role));
        user.setStatus("offline");
        userRepository.save(user);
    }
    
    private void createVehicle(String id, String brand, String model, String plate, int maxWeight, double maxVolume, double fuelConsumption) {
        if (vehicleRepository.existsById(id)) return;
        Vehicle vehicle = new Vehicle();
        vehicle.setId(id);
        vehicle.setBrand(brand);
        vehicle.setModel(model);
        vehicle.setLicensePlate(plate);
        vehicle.setMaxWeight(maxWeight);
        vehicle.setMaxVolume(maxVolume);
        vehicle.setFuelConsumption(fuelConsumption);
        vehicle.setStatus("free");
        vehicle.setCreatedAt(LocalDateTime.now());
        vehicleRepository.save(vehicle);
    }
    
    private void createLocation(String id, String city, String address) {
        if (locationRepository.existsById(id)) return;
        Location location = new Location();
        location.setId(id);
        location.setCity(city);
        location.setAddress(address);
        location.setCreatedAt(LocalDateTime.now());
        locationRepository.save(location);
    }
    
    private void createProduct(String id, String name, String sku, String unit, double weight, String category) {
        if (productRepository.existsById(id)) return;
        Product product = new Product();
        product.setId(id);
        product.setName(name);
        product.setSku(sku);
        product.setUnit(unit);
        product.setWeight(weight);
        product.setCategory(category);
        product.setCreatedAt(LocalDateTime.now());
        productRepository.save(product);
    }
    
    private void createPrice(String id, String name, String type, double priceValue, String unit, String description) {
        if (priceRepository.existsById(id)) return;
        PriceReference price = new PriceReference();
        price.setId(id);
        price.setName(name);
        price.setType(PriceReference.PriceType.valueOf(type));
        price.setPriceValue(priceValue);  // Используем новое имя поля
        price.setUnit(unit);
        price.setDescription(description);
        price.setUpdatedAt(LocalDateTime.now());
        priceRepository.save(price);
    }
}
