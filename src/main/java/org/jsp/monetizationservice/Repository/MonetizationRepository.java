package org.jsp.monetizationservice.Repository;

import org.jsp.monetizationservice.Entity.MonetizationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;

public interface MonetizationRepository extends JpaRepository<MonetizationEntity, BigInteger> {

}
