package com.doj0.bank_management_api.limit.entity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.doj0.bank_management_api.account.entity.BankAccount;
import com.doj0.bank_management_api.limit.enums.TransactionLimitPeriod;
import com.doj0.bank_management_api.limit.enums.TransactionLimitType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
    name = "transaction_limits",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_transaction_limit_account_type_period",
            columnNames = {"account_id", "type", "period"}
        )
    }
)
@Getter
@Setter
@NoArgsConstructor
public class TransactionLimit {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private BankAccount account;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TransactionLimitType type;

    @Column(name = "limit_amount", nullable = false, precision = 19, scale = 4)
    private BigDecimal limitAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TransactionLimitPeriod period;

    @Column(nullable = false)
    private boolean enabled = true;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;


    // Relations

    @OneToMany(mappedBy = "limit", fetch = FetchType.LAZY)
    private List<TransactionLimitUsage> usages = new ArrayList<>();

    public void addUsage(TransactionLimitUsage usage) {
        if (usages.contains(usage)) return;

        usages.add(usage);
        usage.setLimit(this);
    }
}
