package com.creditrisk.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "payment_history")
public class PaymentHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate paymentDate;
    private Double amountPaid;
    private Boolean late;

    @ManyToOne
    @JoinColumn(name = "loan_id")
    private Loan loan;

    public PaymentHistory() {}

    public PaymentHistory(Long id, LocalDate paymentDate, Double amountPaid, Boolean late, Loan loan) {
        this.id = id;
        this.paymentDate = paymentDate;
        this.amountPaid = amountPaid;
        this.late = late;
        this.loan = loan;
    }

    // Getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; }

    public Double getAmountPaid() { return amountPaid; }
    public void setAmountPaid(Double amountPaid) { this.amountPaid = amountPaid; }

    public Boolean getLate() { return late; }
    public void setLate(Boolean late) { this.late = late; }

    public Loan getLoan() { return loan; }
    public void setLoan(Loan loan) { this.loan = loan; }
}
