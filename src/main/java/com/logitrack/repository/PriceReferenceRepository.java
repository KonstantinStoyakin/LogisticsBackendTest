package com.logitrack.repository;

import com.logitrack.entity.PriceReference;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PriceReferenceRepository extends JpaRepository<PriceReference, String> {
}
