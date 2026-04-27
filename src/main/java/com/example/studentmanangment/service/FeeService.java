package com.example.studentmanangment.service;

import com.example.studentmanangment.dto.FeeDto;

public interface FeeService {

    void payFee(FeeDto dto);

    Object getMyFees();

    Object getAllFees(); // admin
}