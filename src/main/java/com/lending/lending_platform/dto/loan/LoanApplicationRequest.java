package com.lending.lending_platform.dto.loan;

import com.lending.lending_platform.entity.LoanType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class LoanApplicationRequest {

    @NotNull(message = "Loan amount is required")
    @DecimalMin(value = "1000.00")
    private BigDecimal loanAmount;

    @NotNull(message = "Interest rate is required")
    private BigDecimal interestRate;

    @NotNull(message = "Tenure is required")
    private Integer tenureMonths;

    @NotBlank(message = "Purpose is required")
    private String purpose;

    @NotNull(message = "Loan type is required")
    private LoanType loanType;

}
