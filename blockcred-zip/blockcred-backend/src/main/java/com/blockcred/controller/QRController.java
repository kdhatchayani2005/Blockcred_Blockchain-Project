package com.blockcred.controller;

import com.blockcred.entity.Worker;
import com.blockcred.repository.WorkerRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/qr")
public class QRController {

    private final WorkerRepository workerRepository;

    public QRController(WorkerRepository workerRepository) {
        this.workerRepository = workerRepository;
    }

    @GetMapping("/generate")
    public ResponseEntity<?> generateQRPayload(Authentication authentication) {
        String workerId = authentication.getName();
        Worker worker = workerRepository.findByWorkerId(workerId).orElseThrow();
        
        // The QR code will point to a verification link containing the worker ID
        // In a real application, this link would be a secure route handled by the frontend
        String verificationUrl = "https://blockcred.app/verify/" + workerId;
        
        return ResponseEntity.ok(Map.of(
            "url", verificationUrl,
            "workerName", worker.getFullName(),
            "trade", worker.getTrade()
        ));
    }
}
