package org.example.jakartavadilator;

import jakarta.validation.constraints.NotBlank;

/************************
 * Made by [MR Ferry™]  *
 * on Juni 2026         *
 ************************/

public record UserAddress(@NotBlank String street,
                          @NotBlank String city){
}
