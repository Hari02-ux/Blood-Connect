package com.blooddonation.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Camp {

    private Long id;

    @NotBlank(message = "Camp name is required")
    private String campName;

    @NotNull(message = "Camp date is required")
    private LocalDate campDate;

    @NotBlank(message = "Location is required")
    private String location;

    @NotBlank(message = "Contact person is required")
    private String contactPerson;

    private String contactPhone;

    private String requiredBloodGroups;

    private String description;
}
