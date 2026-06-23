package org.example.jakartavadilator;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.Errors;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/************************
 * Made by [MR Ferry™]  *
 * on Juni 2026         *
 ************************/

@RestController
public class UserController{
	@PostMapping("/create")
	public Object create(@Valid @RequestBody UserRequest userRequest, Errors errors){
		if(errors.hasErrors()){
			return errors.getFieldErrors().stream()
					.collect(Collectors.groupingBy(FieldError::getField,
							Collectors.mapping(FieldError::getDefaultMessage, Collectors.toList())));
		}
		return userRequest;
	}

	public static void main(String[] args){
		//success✅
		UserRequest goodRequest = UserRequest.builder()
				.email("hello@world.com")
				.birthdate(LocalDate.of(2000, 1, 1))
				.username("fafa")
				.password("fu22fa22")
				.addresses(List.of(new UserAddress("jl. H. Agus Salim", "Padang")))
				.balance(BigDecimal.TEN)
				.build();
		goodRequest.validate();
		System.out.println("goodRequest = " + goodRequest);

		//failed❌
		UserRequest badRequest = UserRequest.builder()
				.email("xx")
				.birthdate(LocalDate.now())
				.username("fufu")
				.password("fufu")
				.addresses(List.of(new UserAddress("", "   ")))
				.balance(BigDecimal.valueOf(-1))
				.build();
		badRequest.validate();
		System.out.println("badRequest = " + badRequest);
	}
}
