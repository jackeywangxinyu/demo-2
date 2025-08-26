// src/test/java/com/example/demo/PolicyApplicationRepositoryIT.java
package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.containers.PostgreSQLContainer;

import java.math.BigDecimal;
import java.time.*;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Testcontainers
class PolicyApplicationRepositoryIT {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16.3-alpine");

    @DynamicPropertySource
    static void props(DynamicPropertyRegistry r) {
        r.add("spring.datasource.url", postgres::getJdbcUrl);
        r.add("spring.datasource.username", postgres::getUsername);
        r.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    PolicyApplicationRepository repo;

    @Test
    void save_and_find_by_externalId() {
        var e = new PolicyApplication();
        e.setExternalId("EXT-1");
        e.setPolicyType("A");
        e.setBirthDate(LocalDate.parse("1999-04-02"));
        e.setSumInsured(new BigDecimal("3000000"));
        e.setStatus("CREATED");
        e.setCreatedAt(Instant.parse("2025-01-01T00:00:00Z"));

        repo.save(e);

        var found = repo.findByExternalId("EXT-1").orElseThrow();
        assertThat(found.getPolicyType()).isEqualTo("A");
        assertThat(found.getSumInsured()).isEqualByComparingTo("3000000");
    }
}
