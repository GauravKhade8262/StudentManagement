package com.example.studentmanangment.controller;

import com.example.studentmanangment.dto.FeeDto;
import com.example.studentmanangment.service.FeeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student/fees")
public class FeeController {

    private final FeeService feeService;

    public FeeController(FeeService feeService) {
        this.feeService = feeService;
    }

    @PostMapping("/pay")
    public String payFee(@RequestBody FeeDto dto) {
        feeService.payFee(dto);
        return "Fee paid successfully";
    }

    @GetMapping
    public Object getMyFees() {
        return feeService.getMyFees();
    }
}