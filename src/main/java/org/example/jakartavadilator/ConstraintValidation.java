package org.example.jakartavadilator;

/************************
 * Made by [MR Ferry™]  *
 * on Juni 2026         *
 ************************/

public interface ConstraintValidation{
	default void validate(){
		Validators.validateValue(this);
	}
}
