package com.ps004.property;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name="properties")
public class Property {
 @Id
 @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 private String name;
 private String city;
 private String address;
 private String description;
 public Long getId() { return id; }
 public void setId(Long id) { this.id = id; }
 public String getName() { return name; }
 public void setName(String name) { this.name = name; }
 public String getCity() { return city; }
 public void setCity(String city) { this.city = city; }
 public String getAddress() { return address; }
 public void setAddress(String address) { this.address = address; }
 public String getDescription() { return description; }
 public void setDescription(String description) { this.description = description; }
}