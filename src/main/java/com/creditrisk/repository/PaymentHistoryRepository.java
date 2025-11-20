package com.creditrisk.repository;

import com.creditrisk.model.PaymentHistory;
import com.creditrisk.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentHistoryRepository extends JpaRepository<PaymentHistory, Long> {

    List<PaymentHistory> findByLoan(Loan loan);
}
