package com.example.studentmanangement.serviceImpl;

import com.example.studentmanangement.dto.FeeDto;
import com.example.studentmanangement.entity.Fee;
import com.example.studentmanangement.repository.FeeRepository;
import com.example.studentmanangement.service.FeeService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class FeeServiceImpl implements FeeService {

    private final FeeRepository feeRepository;

    public FeeServiceImpl(FeeRepository feeRepository) {
        this.feeRepository = feeRepository;
    }

    @Override
    public void payFee(FeeDto dto) {

        Fee fee = new Fee();
        fee.setAmount(dto.getAmount());
        fee.setPaymentMethod(dto.getPaymentMethod());
        fee.setPaymentDate(LocalDate.now());
        fee.setStatus("PAID");

        feeRepository.save(fee);
    }

    @Override
    public Object getMyFees() {
        return feeRepository.findAll();
    }

    @Override
    public Object getAllFees() {
        return feeRepository.findAll();
    }
}