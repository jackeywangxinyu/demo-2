package com.example.demo;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;

@Entity
@Table(name = "policy_application")
public class PolicyApplication {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "external_id", unique = true)
  private String externalId;

  private String policyType;
  private LocalDate birthDate;
  private BigDecimal sumInsured;
  private String status;

  @Column(name = "created_at")
  private Instant createdAt;

  public PolicyApplication() {} // JPA用 no-args

  // --- getters/setters ---
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getExternalId() { return externalId; }
  public void setExternalId(String externalId) { this.externalId = externalId; }

  public String getPolicyType() { return policyType; }
  public void setPolicyType(String policyType) { this.policyType = policyType; }

  public LocalDate getBirthDate() { return birthDate; }
  public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

  public BigDecimal getSumInsured() { return sumInsured; }
  public void setSumInsured(BigDecimal sumInsured) { this.sumInsured = sumInsured; }

  public String getStatus() { return status; }
  public void setStatus(String status) { this.status = status; }

  public Instant getCreatedAt() { return createdAt; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
