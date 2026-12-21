package carsharing.carservice.service;

import carsharing.carservice.dto.CarRequestDto;
import carsharing.carservice.dto.CarResponseDto;
import java.util.List;

public interface CarService {
    CarResponseDto save(CarRequestDto carDto);

    List<CarResponseDto> findAll();

    CarResponseDto findById(Long id);

    CarResponseDto updateCar(Long id, CarRequestDto updatedCarDto);

    void deleteCar(Long id);
}
