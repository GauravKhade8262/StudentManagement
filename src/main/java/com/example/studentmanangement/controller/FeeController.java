package com.example.studentmanangement.controller;

import com.example.studentmanangement.dto.FeeDto;
import com.example.studentmanangement.service.FeeService;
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