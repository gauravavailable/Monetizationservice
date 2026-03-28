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
@Table(name = "exercise_master")
public class ExerciseEntity {
    private BigInteger monetizationId;
    @Id
    @Column(name = "alt_key")
    private BigInteger altKey;
    @Column(name = "exercise_date")
    private Date exerciseDate;
    @Column(name = "approved_date")
    private Date approvedDate;
    @Column(name = "remarks")
    private String remarks;
    @Column(name = "sold_options")
    private Double soldOptions;
    @Column(name = "created_date")
    private Date createdDate;
    @Column(name = "modified_date")
    private Date modifiedDate;
}
