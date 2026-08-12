package com.lending.lending_platform.service;

import com.lending.lending_platform.dto.loan.LoanApplicationRequest;
import com.lending.lending_platform.dto.loan.LoanResponse;

public interface LoanService {

    LoanResponse applyLoan(LoanApplicationRequest request);

}
