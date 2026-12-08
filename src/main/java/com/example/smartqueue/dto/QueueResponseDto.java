package com.example.smartqueue.dto;

import com.example.smartqueue.enmus.CustomerStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class QueueResponseDto {
    private Long id;
    private String name;
    private LocalDateTime createdAt;
    private CustomerStatus status;
}
