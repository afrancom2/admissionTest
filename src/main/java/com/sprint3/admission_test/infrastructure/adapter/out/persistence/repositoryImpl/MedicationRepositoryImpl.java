package com.sprint3.admission_test.infrastructure.adapter.out.persistence.repositoryImpl;

import com.sprint3.admission_test.application.ports.out.IMedicationRepository;
import com.sprint3.admission_test.domain.model.dto.MedicationDto;
import com.sprint3.admission_test.domain.model.Category;
import com.sprint3.admission_test.domain.model.Medication;
import com.sprint3.admission_test.infrastructure.adapter.out.persistence.jpaRepository.CategoryJpaRepository;
import com.sprint3.admission_test.infrastructure.adapter.out.persistence.jpaRepository.MedicationJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class MedicationRepositoryImpl implements IMedicationRepository {

    @Autowired
    private MedicationJpaRepository medicationJpaRepository;

    @Autowired
    private CategoryJpaRepository categoryJpaRepository;

    @Override
    public Optional<Medication> findById(Long id) {
        return medicationJpaRepository.findById(id);
    }

    @Override
    public Medication saveMedication(MedicationDto medicationDto) {
        Category category = categoryJpaRepository.findByName(medicationDto.getCategory_name());
        return medicationJpaRepository.save(
                Medication.builder()
                        .name(medicationDto.getName())
                        .description(medicationDto.getDescription())
                        .price(medicationDto.getPrice())
                        .expirationDate(medicationDto.getExpiration_date())
                        .category(category)
                        .build());
    }

    @Override
    public List<Medication> getMedicationsByDate(String categoryName, LocalDate expirationDate) {
        Category category = categoryJpaRepository.findByName(categoryName);
        return medicationJpaRepository.findAll().stream()
                .filter(medication -> medication.getExpirationDate().isAfter(expirationDate))
                .filter(medication -> Objects.equals(medication.getName(), category.getName()))
                .toList();
    }
}
