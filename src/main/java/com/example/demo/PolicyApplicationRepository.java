// src/main/java/com/example/demo/PolicyApplicationRepository.java
package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PolicyApplicationRepository extends JpaRepository<PolicyApplication, Long> {
  Optional<PolicyApplication> findByExternalId(String externalId);
}
