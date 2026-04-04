package com.blooddonation.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Donation {

    private Long id;

    @NotNull(message = "Donor is required")
    private Long userId;

    @NotNull(message = "Camp is required")
    private Long campId;

    @NotNull(message = "Donation date is required")
    private LocalDate donationDate;

    @Min(value = 100, message = "Volume must be at least 100 ml")
    private Integer volumeMl;

    private String remarks;

    // Transient display fields (not stored, populated by service)
    private String donorName;
    private String donorBloodGroup;
    private String campName;
}
