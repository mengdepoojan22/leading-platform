package com.lending.lending_platform.controller;

import com.lending.lending_platform.dto.loan.LoanApplicationRequest;
import com.lending.lending_platform.dto.loan.LoanResponse;
import com.lending.lending_platform.service.LoanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @PostMapping
    public ResponseEntity<LoanResponse> applyLoan(@Valid @RequestBody LoanApplicationRequest request){
        return ResponseEntity.ok(
                loanService.applyLoan(request)
        );
    }

}
