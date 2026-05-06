package com.example.studentmanangement.service;

import com.example.studentmanangement.dto.FeeDto;

public interface FeeService {

    void payFee(FeeDto dto);

    Object getMyFees();

    Object getAllFees(); // admin
}