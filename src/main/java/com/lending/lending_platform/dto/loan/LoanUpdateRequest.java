package com.lending.lending_platform.dto.loan;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoanUpdateRequest {

    @NotBlank
    private String purpose;

}
