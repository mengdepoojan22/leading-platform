package com.lending.lending_platform.repository;



import com.lending.lending_platform.entity.Loan;
import com.lending.lending_platform.entity.LoanStatus;
import com.lending.lending_platform.entity.LoanType;
import com.lending.lending_platform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

    Optional<Loan> findByLoanNumber(String loanNumber);
    List<Loan> findByUser(User user);
    List<Loan> findByStatus(LoanStatus status);
    boolean existsByLoanNumber(String loanNumber);
    long countByUserAndStatusIn(User user, List<LoanStatus> statuses);
    boolean existsByUserAndLoanTypeAndStatusIn(User user, LoanType loanType, List<LoanStatus> statuses);

}
