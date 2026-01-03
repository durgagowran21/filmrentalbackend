
package com.example.filmrental.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.AccessMode;

@Data
public class RentalDto {
	@Schema(accessMode = AccessMode.READ_ONLY)
	@NotNull
	@Positive
	private Long rentalId;
    @NotNull(message = "inventoryId is required")
    @Positive(message = "inventoryId must be positive")
    private Long inventoryId;

    @NotNull(message = "customerId is required")
    @Positive(message = "customerId must be positive")
    private Long customerId;

    @NotNull(message = "staffId is required")
    @Positive(message = "staffId must be positive")
    private Long staffId;

    @NotNull
   private LocalDateTime returnDate;
    private LocalDateTime rentalDate;
    private LocalDateTime lastUpdate;

   
}
