package com.doj0.bank_management_api.limit.entity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
    name = "transaction_limit_usages",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uq_transaction_limit_usage_limit_period",
            columnNames = {"limit_id", "period_start"}
        )
    }
)
@Getter
@Setter
@NoArgsConstructor
public class TransactionLimitUsage {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "limit_id", nullable = false)
    private TransactionLimit limit;

    @Column(name = "period_start", nullable = false)
    private Instant periodStart;

    @Column(name = "amount_used", nullable = false, precision = 19, scale = 4)
    private BigDecimal amountUsed;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;
}
