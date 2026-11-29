package com.ps004.reservation;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name="reservations")
public class Reservation {
 @Id
 @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 private Long userId;
 private Long propertyId;
 private Long roomId;
 private java.time.LocalDate checkIn;
 private java.time.LocalDate checkOut;
 private Integer guests;
 private String status;
 public Long getId() { return id; }
 public void setId(Long id) { this.id = id; }
 public Long getUserId() { return userId; }
 public void setUserId(Long userId) { this.userId = userId; }
 public Long getPropertyId() { return propertyId; }
 public void setPropertyId(Long propertyId) { this.propertyId = propertyId; }
 public Long getRoomId() { return roomId; }
 public void setRoomId(Long roomId) { this.roomId = roomId; }
 public java.time.LocalDate getCheckIn() { return checkIn; }
 public void setCheckIn(java.time.LocalDate checkIn) { this.checkIn = checkIn; }
 public java.time.LocalDate getCheckOut() { return checkOut; }
 public void setCheckOut(java.time.LocalDate checkOut) { this.checkOut = checkOut; }
 public Integer getGuests() { return guests; }
 public void setGuests(Integer guests) { this.guests = guests; }
 public String getStatus() { return status; }
 public void setStatus(String status) { this.status = status; }
}