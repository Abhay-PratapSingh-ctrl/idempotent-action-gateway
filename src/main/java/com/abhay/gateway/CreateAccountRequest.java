package com.abhay.gateway;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
public record CreateAccountRequest(
        @NotBlank String owner,
        @NotBlank @Pattern(regexp = "^[A-Z]{3}$", message = "currency must be three uppercase letters") String currency
) {


}
