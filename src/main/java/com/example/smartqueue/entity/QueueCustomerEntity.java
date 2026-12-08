package com.example.smartqueue.entity;

import com.example.smartqueue.enmus.CustomerStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

import static jakarta.persistence.EnumType.STRING;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="queue_customer")
public class QueueCustomerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Enumerated(STRING)
    private CustomerStatus status;
    @CreationTimestamp
    private LocalDateTime createdAt;
}
