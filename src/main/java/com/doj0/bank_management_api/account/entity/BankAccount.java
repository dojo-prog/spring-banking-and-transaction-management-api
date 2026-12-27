package com.doj0.bank_management_api.account.entity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.doj0.bank_management_api.account.enums.BankAccountStatus;
import com.doj0.bank_management_api.customer.entity.Customer;
import com.doj0.bank_management_api.fraud.entity.FraudAlert;
import com.doj0.bank_management_api.limit.entity.TransactionLimit;
import com.doj0.bank_management_api.transaction.entity.LedgerEntry;
import com.doj0.bank_management_api.transfer.entity.FundTransfer;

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
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "bank_accounts")
@Getter
@Setter
@NoArgsConstructor
public class BankAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "account_number", nullable = false, unique = true, length = 150)
    private String accountNumber;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal balance = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private BankAccountStatus status = BankAccountStatus.PENDING;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;


    // Relations

    @OneToMany(mappedBy = "account", fetch = FetchType.LAZY)
    private List<LedgerEntry> ledgerEntries = new ArrayList<>();

    public void addLedgerEntry(LedgerEntry entry) {
        if (ledgerEntries.contains(entry)) return; 

        ledgerEntries.add(entry);
        entry.setAccount(this);
    }

    @OneToMany(mappedBy = "senderAccount", fetch = FetchType.LAZY)
    private List<FundTransfer> sentTransfers = new ArrayList<>();

    public void addSentTransfer(FundTransfer sentTransfer) {
        if (sentTransfers.contains(sentTransfer)) return; 

        sentTransfers.add(sentTransfer);
        sentTransfer.setSenderAccount(this);
    }

    @OneToMany(mappedBy = "recipientAccount", fetch = FetchType.LAZY)
    private List<FundTransfer> receivedTransfers = new ArrayList<>();

    public void addReceivedTransfer(FundTransfer receivedTransfer) {
        if (receivedTransfers.contains(receivedTransfer)) return; 

        receivedTransfers.add(receivedTransfer);
        receivedTransfer.setRecipientAccount(this);
    }

    @OneToMany(mappedBy = "account", fetch = FetchType.LAZY)
    private List<TransactionLimit> transactionLimits = new ArrayList<>();

    public void addTransactionLimit(
        TransactionLimit transactionLimit
    ) {
        if (transactionLimits.contains(transactionLimit)) return; 

        transactionLimits.add(transactionLimit);
        transactionLimit.setAccount(this);
    }

    @OneToMany(mappedBy = "account", fetch = FetchType.LAZY)
    private List<FraudAlert> fraudAlerts = new ArrayList<>();

    public void addFraudAlert(FraudAlert alert) {
        if (fraudAlerts.contains(alert)) return; 

        fraudAlerts.add(alert);
        alert.setAccount(this);
    }
}
