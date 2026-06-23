package org.example.jakartavadilator;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/************************
 * Made by [MR Ferry™]  *
 * on Juni 2026         *
 ************************/

@Builder
public record UserRequest(@NotBlank(message = "must not be blank") String username,
                          @NotNull(message = "must not null") @Past LocalDate birthdate,
                          @NotBlank(message = "must not be blank") @Email(message = "must valid email format") String email,
                          @NotNull(message = "must not null") @PositiveOrZero(message = "must not be negative") BigDecimal balance,
                          @NotBlank(message = "must not be blank") @Size(min = 8, max = 64, message = "must between 8 or 64 charaters") @Pattern(regexp = ".*[a-zA-Z].*", message = "must contain a letter")
                          @Pattern(regexp = ".*\\d.*", message = "must contain a number") String password,
                          @Valid @NotEmpty List<UserAddress> addresses) implements ConstraintValidation{

    @AssertTrue(message = "username must not equals password")
    boolean isUsernameEqualsPassword() {
        return !username.equals(password);
    }

}
