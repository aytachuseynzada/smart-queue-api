package com.example.smartqueue.controller;

import com.example.smartqueue.dto.QueueRequestDto;
import com.example.smartqueue.dto.QueueResponseDto;
import com.example.smartqueue.service.QueueService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@RestController
@RequestMapping("/api/queue")
@RequiredArgsConstructor
public class QueueController {
    private final QueueService queueService;
    @PostMapping
    @ResponseStatus(CREATED)
    public QueueResponseDto addCustomer(@Valid @RequestBody QueueRequestDto dto) {
        return queueService.addCustomer(dto);
    }
    @GetMapping
    public List<QueueResponseDto> getWaitingCustomers() {
        return queueService.getWaitingCustomers();
    }
    @PostMapping("/next")
    public QueueResponseDto callNextCustomer() {
        return queueService.callNextCustomer();
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void deleteCustomerById(@PathVariable Long id){
        queueService.deleteCustomerById(id);
    }
    @GetMapping("/{id}")
    public int getQueuePositionByCustomerId(@PathVariable Long id) {
        return queueService.getQueuePositionByCustomerId(id);
    }
}
