package com.example.smartqueue.service;

import com.example.smartqueue.controller.QueueController;
import com.example.smartqueue.dto.QueueRequestDto;
import com.example.smartqueue.dto.QueueResponseDto;
import com.example.smartqueue.enmus.CustomerStatus;
import com.example.smartqueue.entity.QueueCustomerEntity;
import com.example.smartqueue.exception.CustomerNotFoundException;
import com.example.smartqueue.exception.CustomerNotWaitingException;
import com.example.smartqueue.exception.CustomerPositionNotFoundException;
import com.example.smartqueue.exception.QueueEmptyException;
import com.example.smartqueue.mapper.QueueMapper;
import com.example.smartqueue.repository.QueueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QueueService {
    private final QueueRepository queueRepository;
    public QueueResponseDto addCustomer(QueueRequestDto queueRequestDto) {
        QueueCustomerEntity customer = QueueMapper.mapToEntity(queueRequestDto);
        return QueueMapper.mapToDto(queueRepository.save(customer));
    }
    public List<QueueResponseDto> getWaitingCustomers() {
        return queueRepository
                .findByStatusOrderByCreatedAtAsc(CustomerStatus.Waiting)
                .stream()
                .map(QueueMapper::mapToDto)
                .toList();
    }
    @Transactional
    public QueueResponseDto callNextCustomer(){
        QueueCustomerEntity customer =  queueRepository
                .findFirstByStatusOrderByCreatedAtAsc(CustomerStatus.Waiting)
                .orElseThrow(() -> new QueueEmptyException("Queue is empty"));
        customer.setStatus(CustomerStatus.Serving);
        return QueueMapper.mapToDto(queueRepository.save(customer));
    }
    public void deleteCustomerById(Long id){
        QueueCustomerEntity customer = queueRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found"));
        queueRepository.delete(customer);
    }
    public int getQueuePositionByCustomerId(Long id) {
        QueueCustomerEntity customer = queueRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found"));

        if (customer.getStatus() != CustomerStatus.Waiting) {
            throw new CustomerNotWaitingException("Customer is not waiting");
        }

        List<QueueCustomerEntity> customers = queueRepository
                .findByStatusOrderByCreatedAtAsc(CustomerStatus.Waiting);

        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId().equals(id)) {
                return i + 1;
            }
        }

        throw new CustomerPositionNotFoundException("Customer position not found");
    }
}
