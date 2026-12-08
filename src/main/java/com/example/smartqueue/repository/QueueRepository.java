package com.example.smartqueue.repository;

import com.example.smartqueue.enmus.CustomerStatus;
import com.example.smartqueue.entity.QueueCustomerEntity;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QueueRepository extends JpaRepository<QueueCustomerEntity,Long> {
    List<QueueCustomerEntity> findByStatusOrderByCreatedAtAsc(CustomerStatus status);
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<QueueCustomerEntity> findFirstByStatusOrderByCreatedAtAsc(CustomerStatus status);
}
