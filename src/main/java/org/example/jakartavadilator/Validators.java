package org.example.jakartavadilator;

import jakarta.validation.*;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.experimental.UtilityClass;
import org.hibernate.validator.messageinterpolation.ParameterMessageInterpolator;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/************************
 * Made by [MR Ferry™]  *
 * on Juni 2026         *
 ************************/

@UtilityClass
public class Validators{
	public static <O> O validateValue(O object){
		if(Objects.isNull(object)){
			throw new ConstraintViolationException("The object to be validated must not be null", null);
		}
		Set<ConstraintViolation<O>> violations = ValidationHolder.validate(object);
		if(!violations.isEmpty()){
			Map<Path, List<String>> violationsByPath = violations.stream()
					.collect(Collectors.groupingBy(ConstraintViolation::getPropertyPath,
							Collectors.mapping(ConstraintViolation::getMessage, Collectors.toList())));
			throw new ConstraintViolationException(violationsByPath.toString(), violations);
		}
		return object;
	}

	@NoArgsConstructor(access = AccessLevel.PACKAGE)
	static class ValidationHolder{
		private static final Validator validator;

		static{
			try(ValidatorFactory validatorFactory = Validation.byDefaultProvider()
					.configure()
					.messageInterpolator(new ParameterMessageInterpolator())
					.buildValidatorFactory()){
				validator = validatorFactory.getValidator();
			}
		}

		static <T> Set<ConstraintViolation<T>> validate(T obj){
			return validator.validate(obj);
		}

	}
}
