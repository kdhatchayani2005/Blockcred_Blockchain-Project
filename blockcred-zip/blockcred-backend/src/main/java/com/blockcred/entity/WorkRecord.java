package com.blockcred.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class WorkRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "worker_id", nullable = false)
    private Worker worker;

    private String employerName;
    private String role;
    
    private LocalDate startDate;
    private LocalDate endDate;
    
    private String status; // VERIFIED, PENDING
    private String blockchainHash; // optional e.g. 0x5a3c...f7e2
    private Double paymentAmount;
}
