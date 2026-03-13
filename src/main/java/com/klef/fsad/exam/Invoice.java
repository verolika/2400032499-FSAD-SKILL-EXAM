package com.klef.fsad.exam;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "invoice")
public class Invoice {

    @Id
    @Column(name = "id", nullable = false)
    @NotBlank
    private String id;

    @Column(name = "name")
    @NotBlank
    private String name;

    @Column(name = "date")
    @NotNull
    private LocalDateTime date;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    @NotNull
    private InvoiceStatus status;

    @Column(name = "amount")
    @NotNull
    @DecimalMin("0.0")
    private BigDecimal amount;

    // Default constructor
    public Invoice() {}

    public Invoice(String id, String name, LocalDateTime date, InvoiceStatus status, BigDecimal amount) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.status = status;
        this.amount = amount;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public InvoiceStatus getStatus() {
        return status;
    }

    public void setStatus(InvoiceStatus status) {
        this.status = status;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", date=" + date +
                ", status=" + status +
                ", amount=" + amount +
                '}';
    }
}
