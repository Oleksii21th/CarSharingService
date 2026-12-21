package carsharing.carservice.validation;

import carsharing.carservice.exception.badrequest.InvalidCarTypeException;
import carsharing.carservice.model.CarType;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.Arrays;

public class CarTypeValidator implements ConstraintValidator<ValidCarType, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        Arrays.stream(CarType.values())
                .filter(type -> type.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new InvalidCarTypeException(value));

        return true;
    }
}
