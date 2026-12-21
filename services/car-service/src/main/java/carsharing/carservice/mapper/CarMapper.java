package carsharing.carservice.mapper;

import carsharing.carservice.config.MapperConfig;
import carsharing.carservice.dto.CarRequestDto;
import carsharing.carservice.dto.CarResponseDto;
import carsharing.carservice.model.Car;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

@Mapper(config = MapperConfig.class)
public interface CarMapper {
    Car toModel(CarRequestDto carDto);

    CarResponseDto toDto(Car car);

    void updateCarFromDto(CarRequestDto dto, @MappingTarget Car car);

    @Named("FindCarById")
    default Car findCarById(Long carId) {
        Car car = new Car();
        car.setId(carId);
        return car;
    }
}
