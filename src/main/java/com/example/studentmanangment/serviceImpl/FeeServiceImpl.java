package com.example.studentmanangment.serviceImpl;

import com.example.studentmanangment.dto.FeeDto;
import com.example.studentmanangment.entity.Fee;
import com.example.studentmanangment.repository.FeeRepository;
import com.example.studentmanangment.service.FeeService;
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