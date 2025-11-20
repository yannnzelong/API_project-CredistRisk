package com.creditrisk.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "loans")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;
    private Integer durationMonths;
    private Double interestRate;
    private LocalDate startDate;
    private String status;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    public Loan() {}

    public Loan(Long id, Double amount, Integer durationMonths, Double interestRate, LocalDate startDate, String status, Client client) {
        this.id = id;
        this.amount = amount;
        this.durationMonths = durationMonths;
        this.interestRate = interestRate;
        this.startDate = startDate;
        this.status = status;
        this.client = client;
    }

    // Getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public Integer getDurationMonths() { return durationMonths; }
    public void setDurationMonths(Integer durationMonths) { this.durationMonths = durationMonths; }

    public Double getInterestRate() { return interestRate; }
    public void setInterestRate(Double interestRate) { this.interestRate = interestRate; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
}
