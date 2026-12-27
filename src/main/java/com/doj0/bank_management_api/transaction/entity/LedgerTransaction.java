package com.doj0.bank_management_api.transaction.entity;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import com.doj0.bank_management_api.fraud.entity.FraudAlert;
import com.doj0.bank_management_api.transaction.enums.LedgerTransactionStatus;
import com.doj0.bank_management_api.transaction.enums.LedgerTransactionType;
import com.doj0.bank_management_api.transfer.entity.FundTransfer;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "ledger_transactions")
@Getter
@Setter
@NoArgsConstructor
public class LedgerTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "reference_number", nullable = false, unique = true)
    private UUID referenceNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private LedgerTransactionType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private LedgerTransactionStatus status;

    @Column(columnDefinition = "text")
    private String description;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "posted_at")
    private Instant postedAt;


    // Relations

    @OneToMany(mappedBy = "transaction", fetch = FetchType.LAZY)
    private List<LedgerEntry> entries = new ArrayList<>();

    public void addEntry(LedgerEntry entry) {
        if (entries.contains(entry)) return; 

        entries.add(entry);
        entry.setTransaction(this);
    }

    @OneToMany(mappedBy = "ledgerTransaction", fetch = FetchType.LAZY)
    private List<FundTransfer> fundTransfers = new ArrayList<>();

    public void addFundTransfer(FundTransfer transfer) {
        if (fundTransfers.contains(transfer)) return;

        fundTransfers.add(transfer);
        transfer.setLedgerTransaction(this);
    }

    @OneToMany(mappedBy = "transaction", fetch = FetchType.LAZY)
    private List<FraudAlert> fraudAlerts = new ArrayList<>();

    public void addFraudAlert(FraudAlert alert) {
        if (fraudAlerts.contains(alert)) return; 

        fraudAlerts.add(alert);
        alert.setTransaction(this);
    }
}
