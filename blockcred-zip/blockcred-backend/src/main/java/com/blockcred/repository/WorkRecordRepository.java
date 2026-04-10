package com.blockcred.repository;

import com.blockcred.entity.WorkRecord;
import com.blockcred.entity.Worker;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkRecordRepository extends JpaRepository<WorkRecord, Long> {
    List<WorkRecord> findByWorker(Worker worker);
}
