package com.lending.lending_platform.dto.loan;

import com.lending.lending_platform.entity.LoanType;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class LoanApplicationRequest {

    @NotNull(message = "Loan amount is required")
    @DecimalMin(value = "1000.00",
            message = "Minimum loan amount is 1000")
    @DecimalMax(value = "5000000.00",
            message = "Maximum loan amount is 5000000")
    private BigDecimal loanAmount;

    @NotNull(message = "Interest rate is required")
    @DecimalMin(value = "0.00",
            inclusive = false,
            message = "Interest rate must be greater than zero")
    @DecimalMax(value = "30.00",
            message = "Interest rate cannot exceed 30 percent")
    private BigDecimal interestRate;


    @NotNull(message = "Loan tenure is required")
    @Min(value = 6, message = "Minimum loan tenure is 6 months")
    @Max(value = 360, message = "Maximum loan tenure is 360 months")
    private Integer tenureMonths;

    @NotBlank(message = "Purpose is required")
    private String purpose;

    @NotNull(message = "Loan type is required")
    private LoanType loanType;

}
