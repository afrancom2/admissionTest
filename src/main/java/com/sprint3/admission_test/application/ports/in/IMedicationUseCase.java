package com.sprint3.admission_test.application.ports.in;

import com.sprint3.admission_test.domain.model.dto.MedicationDto;
import com.sprint3.admission_test.domain.model.Medication;

import java.time.LocalDate;
import java.util.List;

public interface IMedicationUseCase {
    Medication getMedicationById(Long id);
    Medication saveMedication(MedicationDto medicationDto);
    List<Medication> getMedicationsByDate(String category, LocalDate expirationDate);
}
