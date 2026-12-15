package com.lending.lending_platform.service.impl;

import com.lending.lending_platform.dto.loan.LoanApplicationRequest;
import com.lending.lending_platform.dto.loan.LoanResponse;
import com.lending.lending_platform.entity.Loan;
import com.lending.lending_platform.entity.LoanStatus;
import com.lending.lending_platform.entity.User;
import com.lending.lending_platform.exception.BusinessValidationException;
import com.lending.lending_platform.exception.UserNotFoundException;
import com.lending.lending_platform.repository.LoanRepository;
import com.lending.lending_platform.repository.UserRepository;
import com.lending.lending_platform.service.LoanService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;
    private final UserRepository userRepository;


    private static final List<LoanStatus> ACTIVE_STATUSES =
            List.of(
                    LoanStatus.DRAFT,
                    LoanStatus.SUBMITTED,
                    LoanStatus.UNDER_REVIEW,
                    LoanStatus.DOCUMENT_PENDING,
                    LoanStatus.APPROVED,
                    LoanStatus.DISBURSED
            );

    private static final int MAX_ACTIVE_LOANS = 3;

//    public LoanServiceImpl(LoanRepository loanRepository, UserRepository userRepository) {
//        this.loanRepository = loanRepository;
//        this.userRepository = userRepository;
//    }

    @Transactional
    @Override
    public LoanResponse applyLoan(LoanApplicationRequest request) {
        log.info("Loan application started");
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        log.info("Processing loan application for user: {}", email);
        User user = userRepository.findByEmail(email).orElseThrow(UserNotFoundException::new);
        String loanNumber = generateLoanNumber();
        log.info("Generated loan number: {}", loanNumber);

        // Check maximum active loans
        long activeLoanCount = loanRepository.countByUserAndStatusIn(user, ACTIVE_STATUSES);

        if (activeLoanCount >= MAX_ACTIVE_LOANS) {
            throw new BusinessValidationException("You cannot have more than 3 active loans");
        }

        // Check duplicate active loan application
        boolean duplicateLoan =
                loanRepository.existsByUserAndLoanTypeAndStatusIn(user, request.getLoanType(), ACTIVE_STATUSES);

        if (duplicateLoan) {
            throw new BusinessValidationException("You already have an active application for this loan type");
        }

        Loan loan = Loan.builder()
                .loanNumber(loanNumber)
                .user(user)
                .loanAmount(request.getLoanAmount())
                .interestRate(request.getInterestRate())
                .tenureMonths(request.getTenureMonths())
                .purpose(request.getPurpose())
                .loanType(request.getLoanType())
                .status(LoanStatus.DRAFT)
                .applicationDate(LocalDateTime.now())
                .build();
        Loan savedLoan = loanRepository.save(loan);
        log.info(
                "Loan created successfully. Loan number: {}",
                savedLoan.getLoanNumber()
        );

        return mapToResponse(savedLoan);
    }

    private LoanResponse mapToResponse(Loan loan) {
        return LoanResponse.builder()
                .loanNumber(loan.getLoanNumber())
                .loanAmount(loan.getLoanAmount())
                .interestRate(loan.getInterestRate())
                .tenureMonths(loan.getTenureMonths())
                .purpose(loan.getPurpose())
                .loanType(loan.getLoanType())
                .status(loan.getStatus())
                .build();
    }
    private String generateLoanNumber() {
        return "LN-" + System.currentTimeMillis();
    }
}
