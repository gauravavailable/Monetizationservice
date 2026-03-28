package org.jsp.monetizationservice.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigInteger;
import java.util.Date;

@Data
@Entity
@Table(name = "monetization")
public class MonetizationEntity {
    @Id
    @Column(name = "alt_key")
    private BigInteger altKey;
    @Column(name = "vested_options")
    private Double vestedOptions;
    @Column(name = "grant_id")
    private BigInteger grantId;
    @Column(name = "create_date")
    private Date createDate;
    @Column(name = "modified_date")
    private Date modifiedDate;

}
