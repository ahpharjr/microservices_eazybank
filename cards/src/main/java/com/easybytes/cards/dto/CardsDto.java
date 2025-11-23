package com.easybytes.cards.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(
        name = "Cards",
        description = "Schema to hold Card Information"
)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CardsDto {

    @NotEmpty(message = "Mobile number cannot be a null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile Number must be 10 digits")
    @Schema(description = "Mobile number of customer", example = "2505278413")
    private String mobileNumber;

    @Pattern(regexp = "(^$|[0-9]{12})", message = "Card Number must be 12 digits")
    @NotEmpty(message = "Mobile number cannot be a null or empty")
    @Schema(description = "Card Number of the customer", example = "100245673012")
    private String cardNumber;

    @NotEmpty(message = "Mobile number cannot be a null or empty")
    @Schema(description = "Type of the card", example = "Credit Card")
    private String cardType;

    @Positive(message = "Total limit should be greater than zero ")
    @Schema(description = "Total amount limit available against a card", example = "100000000")
    private int totalLimit;

    @PositiveOrZero(message = "Amount used must be equal or greater than 0")
    @Schema(description = "Total amount used by a Customer", example = "55555")
    private int amountUsed;

    @PositiveOrZero(message = "Available amount must be equal or greater than 0")
    @Schema(description = "Total available amount against a card", example = "80000")
    private int availableAmount;
}
