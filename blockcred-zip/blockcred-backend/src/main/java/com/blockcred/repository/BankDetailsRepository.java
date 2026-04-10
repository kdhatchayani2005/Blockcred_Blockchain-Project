package com.blockcred.repository;

import com.blockcred.entity.BankDetails;
import com.blockcred.entity.Worker;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BankDetailsRepository extends JpaRepository<BankDetails, Long> {
    Optional<BankDetails> findByWorker(Worker worker);
}
