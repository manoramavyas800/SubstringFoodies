package org.telusko.fooddeliveryproject.util;

import jakarta.validation.Constraint;

@Constraint(validatedBy = GenderValidator.class)
public @interface ValidPassword {
}
