package com.example.smartqueue.mapper;

import com.example.smartqueue.dto.QueueRequestDto;
import com.example.smartqueue.dto.QueueResponseDto;
import com.example.smartqueue.enmus.CustomerStatus;
import com.example.smartqueue.entity.QueueCustomerEntity;

public interface QueueMapper {
    static QueueCustomerEntity mapToEntity(QueueRequestDto dto) {
        return QueueCustomerEntity.builder()
                .name(dto.getName())
                .status(CustomerStatus.Waiting)
                .build();
    }
    static QueueResponseDto mapToDto(QueueCustomerEntity entity) {
        return QueueResponseDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
