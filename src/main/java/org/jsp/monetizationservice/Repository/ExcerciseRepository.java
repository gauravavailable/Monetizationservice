package org.jsp.monetizationservice.Repository;

import org.jsp.monetizationservice.Entity.ExerciseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;

public interface ExcerciseRepository extends JpaRepository<ExerciseEntity, BigInteger> {
}
