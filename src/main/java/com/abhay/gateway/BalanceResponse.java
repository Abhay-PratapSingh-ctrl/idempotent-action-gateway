package com.abhay.gateway;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.w3c.dom.Text;

public record BalanceResponse(
        Long account_id,
        String currency,
        Long Balance

        )  {
}
