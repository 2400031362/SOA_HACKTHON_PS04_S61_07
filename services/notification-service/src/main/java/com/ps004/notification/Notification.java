package com.ps004.notification;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name="notifications")
public class Notification {
 @Id
 @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 private Long userId;
 private String message;
 private String channel;
 private String status;
 public Long getId() { return id; }
 public void setId(Long id) { this.id = id; }
 public Long getUserId() { return userId; }
 public void setUserId(Long userId) { this.userId = userId; }
 public String getMessage() { return message; }
 public void setMessage(String message) { this.message = message; }
 public String getChannel() { return channel; }
 public void setChannel(String channel) { this.channel = channel; }
 public String getStatus() { return status; }
 public void setStatus(String status) { this.status = status; }
}