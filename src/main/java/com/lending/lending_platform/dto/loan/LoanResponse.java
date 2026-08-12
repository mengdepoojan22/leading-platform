package com.lending.lending_platform.dto.loan;

import com.lending.lending_platform.entity.LoanStatus;
import com.lending.lending_platform.entity.LoanType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class LoanResponse {

    private String loanNumber;
    private BigDecimal loanAmount;
    private BigDecimal interestRate;
    private Integer tenureMonths;
    private String purpose;
    private LoanType loanType;
    private LoanStatus status;
}
