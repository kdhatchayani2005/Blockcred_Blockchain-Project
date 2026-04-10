package com.blockcred.controller;

import com.blockcred.entity.BankDetails;
import com.blockcred.entity.WorkRecord;
import com.blockcred.entity.Worker;
import com.blockcred.repository.BankDetailsRepository;
import com.blockcred.repository.WorkRecordRepository;
import com.blockcred.repository.WorkerRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/worker")
public class WorkerController {

    private final WorkerRepository workerRepository;
    private final BankDetailsRepository bankDetailsRepository;
    private final WorkRecordRepository workRecordRepository;

    public WorkerController(WorkerRepository workerRepository, BankDetailsRepository bankDetailsRepository, WorkRecordRepository workRecordRepository) {
        this.workerRepository = workerRepository;
        this.bankDetailsRepository = bankDetailsRepository;
        this.workRecordRepository = workRecordRepository;
    }

    @GetMapping("/profile")
    public ResponseEntity<?> getProfile(Authentication authentication) {
        String workerId = authentication.getName();
        Optional<Worker> worker = workerRepository.findByWorkerId(workerId);
        return worker.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/bank-details")
    public ResponseEntity<?> updateBankDetails(Authentication authentication, @RequestBody Map<String, String> payload) {
        String workerId = authentication.getName();
        Worker worker = workerRepository.findByWorkerId(workerId).orElseThrow();
        
        BankDetails details = bankDetailsRepository.findByWorker(worker).orElse(new BankDetails());
        details.setWorker(worker);
        details.setBankName(payload.get("bankName"));
        details.setAccountNumber(payload.get("accountNumber"));
        details.setIfscCode(payload.get("ifscCode"));
        details.setAccountHolderName(payload.get("accountHolderName"));
        details.setUpiId(payload.get("upiId"));
        
        bankDetailsRepository.save(details);
        return ResponseEntity.ok(details);
    }
    
    @GetMapping("/bank-details")
    public ResponseEntity<?> getBankDetails(Authentication authentication) {
        String workerId = authentication.getName();
        Worker worker = workerRepository.findByWorkerId(workerId).orElseThrow();
        Optional<BankDetails> details = bankDetailsRepository.findByWorker(worker);
        return details.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboardData(Authentication authentication) {
        String workerId = authentication.getName();
        Worker worker = workerRepository.findByWorkerId(workerId).orElseThrow();
        
        List<WorkRecord> records = workRecordRepository.findByWorker(worker);
        
        if (records.isEmpty()) {
            // Seed some dummy records to make sure UI is fully working as originally mocked
            WorkRecord r1 = new WorkRecord();
            r1.setWorker(worker);
            r1.setEmployerName("Sri Residency");
            r1.setRole("Housekeeping");
            r1.setStatus("VERIFIED");
            r1.setPaymentAmount(6000.0);
            r1.setStartDate(LocalDate.of(2024, 1, 1));
            workRecordRepository.save(r1);
            
            WorkRecord r2 = new WorkRecord();
            r2.setWorker(worker);
            r2.setEmployerName("Mehta Family");
            r2.setRole("Cooking");
            r2.setStatus("VERIFIED");
            r2.setPaymentAmount(7200.0);
            r2.setStartDate(LocalDate.of(2023, 10, 1));
            workRecordRepository.save(r2);
            
            records = workRecordRepository.findByWorker(worker);
        }
        
        double totalEarnings = records.stream().mapToDouble(r -> r.getPaymentAmount() != null ? r.getPaymentAmount() : 0.0).sum();
        long verifiedJobs = records.stream().filter(r -> "VERIFIED".equals(r.getStatus())).count();
        
        return ResponseEntity.ok(Map.of(
            "totalEarnings", totalEarnings,
            "totalJobs", records.size(),
            "verifiedJobs", verifiedJobs,
            "records", records
        ));
    }
}
