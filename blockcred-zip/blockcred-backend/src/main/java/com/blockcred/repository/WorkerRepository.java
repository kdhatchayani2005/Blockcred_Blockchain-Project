package com.blockcred.repository;

import com.blockcred.entity.Worker;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WorkerRepository extends JpaRepository<Worker, Long> {
    Optional<Worker> findByWorkerId(String workerId);
    Optional<Worker> findByPhone(String phone);
    Optional<Worker> findByEmail(String email);
}
