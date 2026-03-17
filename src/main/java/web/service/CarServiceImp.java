package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CarServiceImp implements CarService{
    private final List<Car> cars;

    {
        cars = new ArrayList<>();
        cars.add(new Car("Honda",1, "Silver"));
        cars.add(new Car("Porsche", 911, "Red"));
        cars.add(new Car("KIA",57, "White"));
        cars.add(new Car("Toyota", 7, "Black"));
        cars.add(new Car("Tesla", 3, "Blue"));
    }

    @Override
    public List<Car> getCars(Integer count) {
        if(count == null || count >= 5) {
            return cars;
        }
        return cars.stream().limit(count).collect(Collectors.toList());
    }
}
