package com.Loan.LoanApplication.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "coverage_master")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Coverage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int coverageId;

    @Column(nullable = false, unique = true)
    private String coverageName;
}
