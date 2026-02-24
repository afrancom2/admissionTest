package com.sprint3.admission_test.domain.model.dto;

import jakarta.persistence.Column;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;

@Builder
@Data
@AllArgsConstructor
public class MedicationDto {
    @Valid
    @NotEmpty
    @NotBlank
    @Size(min = 5, max = 100, message = "El nombre debe respetar el rango entre 5 y 100 caracteres")
    private String name;

    @Valid
    @NotEmpty
    @NotBlank
    @Size(min = 30, max = 255, message = "La descripcion debe respetar el rango entre 30 y 255 caracteres")
    private String description;

    @Valid
    @NotEmpty
    @Positive
    @NotBlank
    @Column(precision = 12, scale = 2)
    private BigDecimal price;

    @NotBlank
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate expiration_date;

    @Valid
    @NotEmpty
    @NotBlank
    @Size(min = 3, max = 50, message = "La categoria debe respetar el rango entre 3 y 50 caracteres")
    private String category_name;
}
