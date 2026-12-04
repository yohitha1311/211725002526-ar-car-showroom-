package com.student.arshowroom.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.student.arshowroom.model.Car;

@Service
public class CarService {
    private final List<Car> cars = List.of(
        new Car("sport-coupe", "Sport Coupe", "Sports", "sport-car.glb",
                "A sample sporty coupe 3D model."),
        new Car("city-hatchback", "City Hatchback", "Hatchback", "hatchback.glb",
                "A sample compact hatchback 3D model."),
        new Car("honda-civic", "Honda Civic", "Sedan", "honda-civic.glb",
                "A simplified sample sedan model labelled Honda Civic; not an official Honda asset.")
    );

    public List<Car> getAllCars() {
        return cars;
    }

    public Car getCarById(String id) {
        return cars.stream()
                .filter(car -> car.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }
}
