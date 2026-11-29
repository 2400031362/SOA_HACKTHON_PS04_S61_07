package com.ps004.payment;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name="payments")
public class Payment {
 @Id
 @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 private Long reservationId;
 private java.math.BigDecimal amount;
 private String method;
 private String status;
 public Long getId() { return id; }
 public void setId(Long id) { this.id = id; }
 public Long getReservationId() { return reservationId; }
 public void setReservationId(Long reservationId) { this.reservationId = reservationId; }
 public java.math.BigDecimal getAmount() { return amount; }
 public void setAmount(java.math.BigDecimal amount) { this.amount = amount; }
 public String getMethod() { return method; }
 public void setMethod(String method) { this.method = method; }
 public String getStatus() { return status; }
 public void setStatus(String status) { this.status = status; }
}