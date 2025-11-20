package com.creditrisk.repository;

import com.creditrisk.model.Loan;
import com.creditrisk.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    List<Loan> findByClient(Client client);
}
