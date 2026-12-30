# Banking and Transaction Management API

A backend project that models core banking workflows through a RESTful API built with **Java 25**, **Spring Boot**, **Spring Security**, **Spring Data JPA**, and **PostgreSQL**.

The system supports customer onboarding, bank account management, deposits, withdrawals, fund transfers, transaction limits, and fraud monitoring. It also explores backend engineering concerns that are important in financial systems, including **double-entry ledger records, transactional consistency, pessimistic locking, idempotent requests, and fine-grained authorization**.

> **Project scope:** This is an educational portfolio project. It demonstrates banking-domain workflows and backend design concepts; it is not intended for handling real funds or production banking operations.

[![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.1-6DB33F?logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-4169E1?logo=postgresql&logoColor=white)](https://www.postgresql.org/)
[![Flyway](https://img.shields.io/badge/Database-Flyway-CC0200)](https://www.red-gate.com/products/flyway/)
[![License](https://img.shields.io/badge/Use-Educational%20%2F%20Portfolio-lightgrey)](#license)

---

## Table of Contents

- [Features](#features)
- [Engineering Highlights](#engineering-highlights)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
  - [1. Clone & Configure Environment](#1-clone--configure-environment)
  - [2. Create the Database](#2-create-the-database)
  - [3. Run the Application](#3-run-the-application)
  - [4. Build & Test](#4-build--test)
- [Configuration](#configuration)
- [Database & Migrations](#database--migrations)
- [Security & Authentication](#security--authentication)
  - [Roles & Permissions](#roles--permissions)
  - [Seeded Users](#seeded-users)
- [API Conventions](#api-conventions)
  - [Response Envelope](#response-envelope)
  - [Error Format](#error-format)
  - [Pagination, Filtering & Sorting](#pagination-filtering--sorting)
  - [Idempotency](#idempotency)
- [API Reference](#api-reference)
- [Business Rules](#business-rules)
  - [Customer Lifecycle](#customer-lifecycle)
  - [Bank Account Lifecycle](#bank-account-lifecycle)
  - [Transactions & Ledger](#transactions--ledger)
  - [Transaction Limits](#transaction-limits)
  - [Fraud Detection](#fraud-detection)
  - [Fraud Alert Lifecycle](#fraud-alert-lifecycle)
- [Example Workflow](#example-workflow)
- [Postman Collection](#postman-collection)
- [Roadmap / Not Yet Exposed](#roadmap--not-yet-exposed)

---

## Features

- **Customer onboarding** – self-registration with address creation, unique customer numbers, and automatic `CUSTOMER` role assignment.
- **JWT authentication** – short-lived access tokens and rotatable, revocable refresh tokens.
- **RBAC** – users, roles, permissions, role-permission mappings, and user-role bindings, enforced with method-level `@PreAuthorize`.
- **Bank accounts** – customers can open up to **3** accounts; lifecycle transitions (`PENDING → ACTIVE → FROZEN → CLOSED`).
- **Double-entry ledger** – deposits, withdrawals, and transfers create balanced `LedgerTransaction` + `LedgerEntry` records and update balances atomically with row-level locking.
- **Idempotent money movement** – required `Idempotency-Key` header on deposit/withdraw/transfer prevents duplicate processing and detects conflicting payloads.
- **Transaction limits** – per-account limits per operation type and period (`PER_TRANSACTION`, `DAILY`, `WEEKLY`, `MONTHLY`) with usage tracking.
- **Fraud detection** – configurable rules (large transactions, rapid transactions, frequent withdrawals, failed attempts, flagged recipients) producing fraud alerts.
- **Failed-attempt tracking** – rolled-back transactions are recorded in a separate transaction for fraud analysis.
- **Consistent error handling** – centralized `GlobalExceptionHandler` with domain-specific exceptions and database constraint translation.
- **Schema migrations** – Flyway-managed PostgreSQL schema with seed data for roles, permissions, and fraud rules.

---

## Engineering Highlights

The project is organized around banking workflows and the consistency requirements they introduce.

- **Ledger-based money movement:** Deposits, withdrawals, and transfers create ledger transactions and corresponding entries rather than relying on balance updates alone.
- **Atomic operations:** Ledger persistence, account balance changes, and related records are handled within transaction boundaries.
- **Concurrency control:** Account rows are locked during money movement; transfers lock both accounts in deterministic UUID order to reduce deadlock risk.
- **Idempotent transaction requests:** Clients provide an `Idempotency-Key` so retries do not execute the same money movement twice.
- **Fine-grained access control:** Role-based access is combined with permission-level authorization through Spring Security.
- **Fraud monitoring:** Configurable rules evaluate transaction activity and generate alerts for investigation.
- **Database versioning:** Flyway owns schema changes, while Hibernate validates the mapped schema at startup.

### High-level transaction flow

```text
Client Request
     |
     v
Authentication & Authorization
     |
     v
Request Validation
     |
     v
Idempotency Check
     |
     v
Business Rules
(limits, account status, balance)
     |
     v
Transactional Money Movement
(lock accounts, write ledger entries,
update balances, persist transfer)
     |
     v
Fraud Rule Evaluation
     |
     v
API Response
```

The flow is a conceptual overview of the documented transaction features; individual operations may differ in their exact execution order.

---

## Tech Stack

| Layer       | Technology                                                          |
| ----------- | ------------------------------------------------------------------- |
| Language    | Java 25                                                             |
| Framework   | Spring Boot 4.2.1 (Web MVC, Data JPA, Security, Validation, Flyway) |
| Database    | PostgreSQL                                                          |
| Migrations  | Flyway (`flyway-database-postgresql`)                               |
| Auth        | JJWT 0.13.0 (HS256) + BCrypt password hashing                       |
| Mapping     | Manual mapper components                                            |
| Boilerplate | Lombok                                                              |
| Build       | Maven Wrapper (`mvnw`, `mvnw.cmd`)                                  |

---

## Project Structure

```
src/main/java/com/doj0/bank_management_api/
├── account/          # Bank accounts, status transitions, search
├── common/           # Shared DTOs, exceptions, GlobalExceptionHandler, utils
├── customer/         # Customer registration, profiles, addresses
├── fraud/            # Fraud rules, alerts, detection engine, failed attempts
├── idempotency/      # Idempotency key persistence and replay handling
├── limit/            # Per-account transaction limits and usage tracking
├── security/
│   ├── auth/         # Login, refresh, logout, register
│   ├── config/       # SecurityFilterChain, PasswordEncoder
│   ├── jwt/          # JWT filter and token service
│   ├── permission/   # Permissions
│   ├── refresh_token/# Refresh token entity/service
│   ├── role/         # Roles, role-permission, user-role assignments
│   ├── seed/         # Startup seeders (roles/permissions, users)
│   ├── user/         # User management
│   └── user_detail/  # UserDetailsService implementation
├── transaction/      # Ledger transactions and entries
└── transfer/         # Fund transfer records

src/main/resources/
├── application.yml
└── db/migration/     # Flyway migrations V1–V24

docs/
└── sb_banking_and_transaction_management.postman_collection.json
```

Each domain package follows a layered layout: `controller`, `service`, `repository`, `entity`, `dto` (`request`/`response`/`reference`), `enums`, `mappers`, `specification`, and `validation`.

---

## Prerequisites

- **JDK 25**
- **PostgreSQL** (locally on port `5432`, or update `spring.datasource.url`)
- Maven Wrapper is included; no separate Maven install required
- Optional: VS Code with the Java extension pack (launch config provided in `.vscode/launch.json`) or Postman

---

## Getting Started

Follow these steps to run the API locally. The commands below assume PostgreSQL is installed and running on the default port.

### 1. Clone & Configure Environment

```bash
git clone <repository-url>
cd bank-management-api
```

Copy `.env.example` to `.env` and fill in the values:

```env
DB_USERNAME=<your_db_username>
DB_PASSWORD=<your_db_password>
JWT_SECRET=<your_jwt_secret>
```

> `JWT_SECRET` is used with `Keys.hmacShaKeyFor(...)`, so it must contain at least **32 bytes** (256 bits) for HS256. Use a strong, randomly generated value. Do not commit `.env` or real credentials to version control.

### 2. Create the Database

The default datasource points to `jdbc:postgresql://localhost:5432/spring_bank_management_dev`.

```sql
CREATE DATABASE spring_bank_management_dev;
```

Flyway runs all migrations automatically on startup; Hibernate is set to `ddl-auto: validate`.

### 3. Run the Application

```bash
# Windows
mvnw.cmd spring-boot:run

# macOS / Linux
./mvnw spring-boot:run
```

The API starts on `http://localhost:8080` by default.

### 4. Build & Test

**Windows (PowerShell):**

```powershell
.\\mvnw.cmd clean test
.\\mvnw.cmd clean package
```

**macOS / Linux:**

```bash
./mvnw clean test
./mvnw clean package
```

The packaged application is generated under `target/`.

---

## Configuration

### Environment Variables

| Variable      | Description                                        |
| ------------- | -------------------------------------------------- |
| `DB_USERNAME` | PostgreSQL username                                |
| `DB_PASSWORD` | PostgreSQL password                                |
| `JWT_SECRET`  | HMAC secret for signing access tokens (≥ 32 bytes) |

The application imports `.env` from the project root via `spring.config.import: optional:file:.env[.properties]`.

### Key Settings (`application.yml`)

| Property                            | Default                                                       | Notes                                     |
| ----------------------------------- | ------------------------------------------------------------- | ----------------------------------------- |
| `spring.datasource.url`             | `jdbc:postgresql://localhost:5432/spring_bank_management_dev` | Change for non-local DB                   |
| `spring.jpa.hibernate.ddl-auto`     | `validate`                                                    | Schema owned by Flyway                    |
| `spring.jpa.show-sql`               | `true`                                                        | SQL logging enabled                       |
| `jwt.access_expiration`             | `900000` ms                                                   | 15 minutes                                |
| `jwt.refresh_expiration`            | `86400000` ms                                                 | 24 hours                                  |
| `app.seed.role-permissions-enabled` | `true`                                                        | Seeds role-permission mappings at startup |
| `app.seed.users-enabled`            | `true`                                                        | Seeds default users at startup            |

---

## Database & Migrations

Flyway migrations live in `src/main/resources/db/migration` and are applied in order:

| Migration   | Purpose                                     |
| ----------- | ------------------------------------------- |
| `V1`        | `customer_addresses`                        |
| `V2`        | `customers`                                 |
| `V3`        | `users`                                     |
| `V4`        | `bank_accounts`                             |
| `V5`        | `ledger_transactions`                       |
| `V6`        | `ledger_entries`                            |
| `V7`        | `fund_transfers`                            |
| `V8`        | `transaction_limits`                        |
| `V9`        | `transaction_limit_usages`                  |
| `V10`–`V11` | `fraud_rules` table + seeded rules          |
| `V12`       | `fraud_alerts`                              |
| `V13`–`V14` | `roles` table + seeded roles                |
| `V15`       | `user_roles`                                |
| `V16`–`V17` | `permissions` table + seeded permissions    |
| `V18`       | `role_permissions`                          |
| `V19`       | `refresh_tokens`                            |
| `V20`       | Fraud rule type check correction            |
| `V21`       | `failed_transaction_attempts`               |
| `V22`       | Reviewer column on `fraud_alerts`           |
| `V23`       | Rename `failureReason` column to snake_case |
| `V24`       | `idempotency_keys`                          |

---

## Security & Authentication

- **Stateless** session management; CSRF disabled (token-based API).
- **Password hashing:** BCrypt.
- **Access tokens:** JWT signed with the configured secret; expiration from `jwt.access_expiration`.
- **Refresh tokens:** persisted in `refresh_tokens`, rotated on refresh, revoked on logout.
- **Login:** `POST /api/v1/auth/login` accepts `email` + `password`; the user is authenticated by username looked up from the email.
- **Authorization:** method-level `@PreAuthorize` checks roles and fine-grained authorities (permissions).

Send the access token on protected endpoints:

```http
Authorization: Bearer <accessToken>
```

### Roles & Permissions

Seeded roles:

| Role            | Summary                                                                                                  |
| --------------- | -------------------------------------------------------------------------------------------------------- |
| `ADMIN`         | All permissions                                                                                          |
| `CUSTOMER`      | Own accounts, deposits, withdrawals, transfers, transactions, entries, statements                        |
| `BANK_TELLER`   | Customer/account servicing, deposits/withdrawals/transfers, read access                                  |
| `BANK_MANAGER`  | Bank teller permissions + verification, freezing/closing, transfer approval, limits, fraud read, reports |
| `FRAUD_ANALYST` | Read access, fraud rules/alert investigation and resolution                                              |
| `AUDITOR`       | All `*_READ` permissions only                                                                            |

`ADMIN` receives every permission; `AUDITOR` automatically receives all permissions ending in `_READ`. Role-permission mappings are created by `RolePermissionSeeder` on startup.

### Seeded Users

When `app.seed.users-enabled=true`, `UserSeeder` creates one user per role. All seeded users share the development password `testPass` (BCrypt-hashed). The `CUSTOMER` user is also linked to a customer profile with a test address.

> **Development only:** These accounts and their shared password are for local testing. Disable user seeding or replace the credentials before deploying any environment that is accessible to others.

| Email                   | Username       | Role            |
| ----------------------- | -------------- | --------------- |
| `admin@dojo.com`        | `admin`        | `ADMIN`         |
| `customer@dojo.com`     | `customer`     | `CUSTOMER`      |
| `teller@dojo.com`       | `teller`       | `BANK_TELLER`   |
| `manager@dojo.com`      | `manager`      | `BANK_MANAGER`  |
| `fraudanalyst@dojo.com` | `fraudanalyst` | `FRAUD_ANALYST` |
| `auditor@dojo.com`      | `auditor`      | `AUDITOR`       |

> Seeding is idempotent: existing users/role-permission pairs are skipped.

---

## API Conventions

Base path: `/api/v1`

### Response Envelope

Successful responses use `ApiResponse<T>`:

```json
{
  "success": true,
  "message": "Bank accounts retrieved successfully",
  "data": {}
}
```

Paginated `data` is a Spring `Page` object.

### Error Format

Errors use `ErrorResponse`:

```json
{
  "timestamp": "2026-01-01T12:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Amount must be greater than zero",
  "fieldErrors": {
    "amount": "Amount must be greater than zero"
  }
}
```

Status mapping:

| Status | Exception family                                                                        |
| ------ | --------------------------------------------------------------------------------------- |
| 400    | `InvalidRequestException`, validation errors, malformed input                           |
| 401    | `UnauthorizedException` / missing or invalid auth                                       |
| 403    | `ForbiddenException` / insufficient permission                                          |
| 404    | `ResourceNotFoundException`                                                             |
| 409    | `ConflictException` (duplication, idempotency conflicts)                                |
| 422    | `BusinessRuleException` (invalid state transitions, limit exceeded, insufficient funds) |
| 500    | `OperationFailedException`, unexpected errors                                           |

Database constraint violations are translated by `DatabaseExceptionTranslator` into domain conflicts.

### Pagination, Filtering & Sorting

List endpoints accept query parameters (defaults: `page=0`, `size=10`, `direction=DESC`):

| Module             | Filters                                                                                                       | Sort fields enum                                   |
| ------------------ | ------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- |
| Customers          | `keyword`, `status`                                                                                           | `CustomerSortField` (default `CREATED_AT`)         |
| Accounts           | `keyword`, `customerId`, `status`, `minBalance`, `maxBalance`                                                 | `BankAccountSortField` (default `CREATED_AT`)      |
| Transactions       | `keyword`, `type`, `status`                                                                                   | `TransactionSortField` (default `CREATED_AT`)      |
| Entries            | `keyword`, `transactionId`, `accountId`, `type`, `minAmount`, `maxAmount`                                     | `EntrySortField` (default `CREATED_AT`)            |
| Transfers          | `keyword`, `ledgerTransactionId`, `senderAccountId`, `recipientAccountId`, `status`, `minAmount`, `maxAmount` | `FundTransferSortField` (default `CREATED_AT`)     |
| Users              | `keyword`, `status`                                                                                           | `UserSortField` (default `CREATED_AT`)             |
| Transaction Limits | `keyword`, `accountId`, `type`, `period`, `enabled`, `minAmount`, `maxAmount`                                 | `TransactionLimitSortField` (default `CREATED_AT`) |
| Fraud Alerts       | `keyword`, `accountId`, `transactionId`, `fraudRuleId`, `ruleType`, `riskLevel`, `status`                     | `FraudAlertSortField` (default `CREATED_AT`)       |

Customer-scoped endpoints (e.g., `/transactions`, `/entries`, `/transfers`) automatically restrict results to the authenticated customer.

### Idempotency

`POST /api/v1/transactions/deposit`, `/withdraw`, and `/transfer` **require** the header:

```http
Idempotency-Key: <unique-key, max 255 chars>
```

Behavior:

- Key scope is `(userId, operation, idempotencyKey)` with a **24-hour TTL**.
- A `SHA-256` hash of the request body is stored with the key.
- Replaying the same key with the **same payload** after completion returns the cached response (HTTP 201) without reprocessing.
- Reusing the same key with a **different payload** returns **409 Conflict** (`IdempotencyKeyConflictException`).
- Missing/blank or over-long keys return **400** (`InvalidIdempotencyKeyException`).

---

## API Reference

All endpoints are relative to `http://localhost:8080/api/v1`. Unless an endpoint is explicitly marked public, send a valid access token using the `Authorization: Bearer <accessToken>` header.

### Auth (`/api/v1/auth`) — Public

| Method | Endpoint    | Description                                                                         |
| ------ | ----------- | ----------------------------------------------------------------------------------- |
| `POST` | `/register` | Register a customer account (creates user + customer + address, assigns `CUSTOMER`) |
| `POST` | `/login`    | Authenticate with email/password; returns user, access token, refresh token         |
| `POST` | `/refresh`  | Rotate refresh token and issue a new token pair                                     |
| `POST` | `/logout`   | Revoke the provided refresh token                                                   |

Register body (`RegisterCustomerRequest`):

```json
{
  "username": "jdoe",
  "firstName": "John",
  "lastName": "Doe",
  "email": "jdoe@example.com",
  "phoneNumber": "09123456789",
  "dateOfBirth": "1990-01-01",
  "address": {
    "addressLine": "123 Main St",
    "barangay": "Poblacion",
    "city": "Manila",
    "province": "Metro Manila",
    "region": "NCR"
  },
  "password": "secret123",
  "confirmPassword": "secret123"
}
```

### Customers

| Method  | Endpoint                              | Access                                                                            | Description               |
| ------- | ------------------------------------- | --------------------------------------------------------------------------------- | ------------------------- |
| `PATCH` | `/api/v1/customers/me/address`        | Role `CUSTOMER`                                                                   | Update own address        |
| `GET`   | `/api/v1/admin/customers`             | `CUSTOMER_READ`                                                                   | Paginated customer search |
| `GET`   | `/api/v1/admin/customers/{id}`        | `CUSTOMER_READ`                                                                   | Get customer by ID        |
| `PATCH` | `/api/v1/admin/customers/{id}/status` | Any of `CUSTOMER_UPDATE`, `CUSTOMER_VERIFY`, `CUSTOMER_SUSPEND`, `CUSTOMER_CLOSE` | Update customer status    |

`PATCH .../status` body: `{ "newStatus": "ACTIVE" }`

### Bank Accounts

| Method  | Endpoint                             | Access                                                                         | Description                             |
| ------- | ------------------------------------ | ------------------------------------------------------------------------------ | --------------------------------------- |
| `GET`   | `/api/v1/accounts`                   | Role `CUSTOMER` + `ACCOUNT_READ`                                               | List own accounts                       |
| `GET`   | `/api/v1/accounts/{id}`              | Role `CUSTOMER` + `ACCOUNT_READ`                                               | Get own account                         |
| `POST`  | `/api/v1/accounts`                   | Role `CUSTOMER` + `ACCOUNT_CREATE`                                             | Open a new account (max 3 per customer) |
| `GET`   | `/api/v1/admin/accounts`             | `ACCOUNT_READ`                                                                 | Paginated account search                |
| `GET`   | `/api/v1/admin/accounts/{id}`        | `ACCOUNT_READ`                                                                 | Get account by ID                       |
| `PATCH` | `/api/v1/admin/accounts/{id}/status` | Any of `ACCOUNT_UPDATE`, `ACCOUNT_FREEZE`, `ACCOUNT_UNFREEZE`, `ACCOUNT_CLOSE` | Update account status                   |

`PATCH .../status` body: `{ "newStatus": "ACTIVE" }`

### Transactions & Entries

| Method | Endpoint                          | Access                                | Description                            |
| ------ | --------------------------------- | ------------------------------------- | -------------------------------------- |
| `POST` | `/api/v1/transactions/deposit`    | Role `CUSTOMER` + `DEPOSIT_CREATE`    | Deposit into own account (idempotent)  |
| `POST` | `/api/v1/transactions/withdraw`   | Role `CUSTOMER` + `WITHDRAWAL_CREATE` | Withdraw from own account (idempotent) |
| `POST` | `/api/v1/transactions/transfer`   | Role `CUSTOMER` + `TRANSFER_CREATE`   | Transfer between accounts (idempotent) |
| `GET`  | `/api/v1/transactions`            | Role `CUSTOMER` + `TRANSACTION_READ`  | List own ledger transactions           |
| `GET`  | `/api/v1/entries`                 | Role `CUSTOMER` + `LEDGER_ENTRY_READ` | List own ledger entries                |
| `GET`  | `/api/v1/admin/transactions`      | `LEDGER_TRANSACTION_READ`             | Search all ledger transactions         |
| `GET`  | `/api/v1/admin/transactions/{id}` | `LEDGER_TRANSACTION_READ`             | Get ledger transaction by ID           |
| `GET`  | `/api/v1/admin/entries`           | `LEDGER_ENTRY_READ`                   | Search all ledger entries              |
| `GET`  | `/api/v1/admin/entries/{id}`      | `LEDGER_ENTRY_READ`                   | Get ledger entry by ID                 |

Request bodies:

```json
// Deposit / Withdraw
{ "accountId": "<uuid>", "amount": 1000.00 }

// Transfer
{ "accountId": "<uuid>", "recipientAccountId": "<uuid>", "amount": 500.00 }
```

### Transfers

| Method | Endpoint                       | Access                            | Description             |
| ------ | ------------------------------ | --------------------------------- | ----------------------- |
| `GET`  | `/api/v1/transfers`            | Role `CUSTOMER` + `TRANSFER_READ` | List own fund transfers |
| `GET`  | `/api/v1/transfers/{id}`       | Role `CUSTOMER` + `TRANSFER_READ` | Get own transfer        |
| `GET`  | `/api/v1/admin/transfers`      | `TRANSFER_READ`                   | Search all transfers    |
| `GET`  | `/api/v1/admin/transfers/{id}` | `TRANSFER_READ`                   | Get transfer by ID      |

### Transaction Limits (Admin)

| Method | Endpoint                                | Access                     | Description                                   |
| ------ | --------------------------------------- | -------------------------- | --------------------------------------------- |
| `GET`  | `/api/v1/admin/transaction-limits`      | `TRANSACTION_LIMIT_READ`   | Paginated limit search                        |
| `GET`  | `/api/v1/admin/transaction-limits/{id}` | `TRANSACTION_LIMIT_READ`   | Get limit by ID                               |
| `PUT`  | `/api/v1/admin/transaction-limits`      | `TRANSACTION_LIMIT_UPDATE` | Update a limit by `(accountId, type, period)` |

```json
{
  "accountId": "<uuid>",
  "type": "WITHDRAWAL",
  "period": "DAILY",
  "limitAmount": 25000.0,
  "enabled": true
}
```

### Fraud Alerts (Admin)

| Method  | Endpoint                                 | Access                                             | Description                            |
| ------- | ---------------------------------------- | -------------------------------------------------- | -------------------------------------- |
| `GET`   | `/api/v1/admin/fraud-alerts`             | `FRAUD_ALERT_READ`                                 | Paginated fraud alert search           |
| `GET`   | `/api/v1/admin/fraud-alerts/{id}`        | `FRAUD_ALERT_READ`                                 | Get fraud alert by ID                  |
| `PATCH` | `/api/v1/admin/fraud-alerts/{id}/status` | `FRAUD_ALERT_INVESTIGATE` or `FRAUD_ALERT_RESOLVE` | Update alert status (records reviewer) |

`PATCH .../status` body: `{ "newStatus": "UNDER_REVIEW" }`

### Users (Admin)

| Method  | Endpoint                          | Access                                              | Description                             |
| ------- | --------------------------------- | --------------------------------------------------- | --------------------------------------- |
| `GET`   | `/api/v1/admin/users`             | `USER_READ`                                         | Paginated user search                   |
| `GET`   | `/api/v1/admin/users/{id}`        | `USER_READ`                                         | Get user by ID                          |
| `POST`  | `/api/v1/admin/users`             | `USER_CREATE`                                       | Create a system user (no customer link) |
| `PATCH` | `/api/v1/admin/users/{id}/status` | Any of `USER_UPDATE`, `USER_DISABLE`, `USER_ENABLE` | Update user status                      |
| `GET`   | `/api/v1/admin/users/{id}/roles`  | `USER_READ`                                         | List roles assigned to a user           |

### Roles & Permissions (Admin)

| Method   | Endpoint                               | Access                   | Description                                                      |
| -------- | -------------------------------------- | ------------------------ | ---------------------------------------------------------------- |
| `GET`    | `/api/v1/admin/roles`                  | `ROLE_READ`              | List all roles                                                   |
| `POST`   | `/api/v1/admin/roles/{id}/permissions` | `ROLE_PERMISSION_ASSIGN` | Assign a permission to a role (`{ "permissionId": "<uuid>" }`)   |
| `DELETE` | `/api/v1/admin/roles/{id}/permissions` | `ROLE_PERMISSION_REVOKE` | Remove a permission from a role (`{ "permissionId": "<uuid>" }`) |
| `POST`   | `/api/v1/admin/roles/{id}/users`       | `USER_ROLE_ASSIGN`       | Assign a role to a user (`{ "userId": "<uuid>" }`)               |
| `DELETE` | `/api/v1/admin/roles/{id}/users`       | `USER_ROLE_REVOKE`       | Remove a role from a user (`{ "userId": "<uuid>" }`)             |
| `GET`    | `/api/v1/admin/permissions`            | `PERMISSION_READ`        | List all permissions                                             |

---

## Business Rules

The following rules describe the behavior documented by the current implementation. They are domain constraints, not a substitute for a formal banking or accounting specification.

### Customer Lifecycle

Statuses: `PENDING_VERIFICATION`, `ACTIVE`, `SUSPENDED`, `CLOSED`.

```
PENDING_VERIFICATION ──▶ ACTIVE ──▶ SUSPENDED ──▶ ACTIVE
        │                  │            │
        └──────▶ CLOSED ◀──┴────────────┘
```

- New registrations start as `PENDING_VERIFICATION` (DB default).
- Transitioning a customer updates linked accounts automatically:
  - `ACTIVE` → accounts set to `ACTIVE`
  - `SUSPENDED` → accounts set to `FROZEN`
  - `CLOSED` → accounts set to `CLOSED`
- `CLOSED` is terminal; invalid transitions raise `InvalidCustomerStatusTransitionException` (422).

### Bank Account Lifecycle

Statuses: `PENDING`, `ACTIVE`, `FROZEN`, `CLOSED`.

```
PENDING ──▶ ACTIVE ──▶ FROZEN
   │           │          │
   │           └──▶ ◀────┘ (unfreeze)
   └──▶ CLOSED ◀──┴────────┘
```

- Opening an account initializes default limits for all operation types and periods.
- Only `ACTIVE` accounts can transact (deposit, withdraw, transfer).
- Closing requires a **zero balance** (`AccountClosureNotAllowedException` otherwise).
- `CLOSED` is terminal; invalid transitions raise `InvalidBankAccountStatusTransitionException` (422).
- Maximum **3** accounts per customer.

### Transactions & Ledger

- **Deposit** — creates a `POSTED` `DEPOSIT` ledger transaction and a `CREDIT` entry; increases balance.
- **Withdrawal** — creates a `POSTED` `WITHDRAWAL` transaction and a `DEBIT` entry; requires sufficient funds; decreases balance.
- **Transfer** — validates sender owns the account, rejects self-transfer, locks both accounts in deterministic UUID order (prevents deadlocks), creates a `POSTED` `TRANSFER` transaction with one `DEBIT` entry (sender) and one `CREDIT` entry (recipient), updates both balances, and creates a `COMPLETED` `FundTransfer` record.
- **Limits** are enforced before the transaction is persisted.
- **Fraud evaluation** runs after the transaction is saved.
- On failure, the main transaction rolls back and a `FAILED` ledger transaction + `FailedTransactionAttempt` row are persisted in a separate `REQUIRES_NEW` transaction via an after-completion hook.

**Accounting semantics**

| Transaction  | Entries                                         |
| ------------ | ----------------------------------------------- |
| `DEPOSIT`    | 1 × `CREDIT` (account)                          |
| `WITHDRAWAL` | 1 × `DEBIT` (account)                           |
| `TRANSFER`   | 1 × `DEBIT` (sender) + 1 × `CREDIT` (recipient) |
| `REVERSAL`   | Reserved enum value                             |

### Transaction Limits

Every account gets limits for each combination of type (`DEPOSIT`, `WITHDRAWAL`, `TRANSFER`) and period (`PER_TRANSACTION`, `DAILY`, `WEEKLY`, `MONTHLY`).

Default limit amounts:

| Period            | Default       |
| ----------------- | ------------- |
| `PER_TRANSACTION` | 10,000,000    |
| `DAILY`           | 50,000,000    |
| `WEEKLY`          | 250,000,000   |
| `MONTHLY`         | 1,000,000,000 |

- Missing limits are lazily created during enforcement.
- `PER_TRANSACTION` compares the transaction amount directly.
- `DAILY`/`WEEKLY`/`MONTHLY` accumulate usage in `transaction_limit_usages` keyed by period start (UTC; weeks start Monday), and reject when `used + amount > limit`.
- Disabled limits are skipped.
- Exceeding a limit raises `TransactionLimitExceededException` (422).

### Fraud Detection

After each successful transaction, enabled `fraud_rules` are evaluated and matching `fraud_alerts` created (deduplicated per account + transaction + rule):

| Rule type              | Seeded threshold | Window     | Trigger                                                                           | Risk level |
| ---------------------- | ---------------- | ---------- | --------------------------------------------------------------------------------- | ---------- |
| `LARGE_TRANSACTION`    | 50,000           | —          | Amount ≥ threshold                                                                | `HIGH`     |
| `RAPID_TRANSACTIONS`   | 5                | 10 minutes | Transaction count ≥ threshold                                                     | `HIGH`     |
| `FREQUENT_WITHDRAWALS` | 5                | 24 hours   | Withdrawal count ≥ threshold                                                      | `MEDIUM`   |
| `FAILED_ATTEMPTS`      | 3                | 24 hours   | Failed attempts ≥ threshold (evaluated on failed-attempt recording)               | `HIGH`     |
| `FLAGGED_RECIPIENT`    | 1                | —          | Recipient has ≥ threshold suspicious alerts (`OPEN`, `UNDER_REVIEW`, `CONFIRMED`) | `CRITICAL` |

### Fraud Alert Lifecycle

Statuses: `OPEN`, `UNDER_REVIEW`, `CONFIRMED`, `FALSE_POSITIVE`, `DISMISSED`.

```
OPEN ──▶ UNDER_REVIEW ──▶ CONFIRMED / FALSE_POSITIVE / DISMISSED
  └──────▶ CONFIRMED / FALSE_POSITIVE / DISMISSED
```

- `OPEN` can move to `UNDER_REVIEW` or directly to any resolved status.
- `UNDER_REVIEW` can move to any resolved status.
- Resolved statuses (`CONFIRMED`, `FALSE_POSITIVE`, `DISMISSED`) are terminal; further changes raise `FraudAlertAlreadyResolvedException`.
- Updating status records the reviewer user and, on resolution, `reviewed_at`.

---

## Example Workflow

```bash
# 1. Register a customer
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username":"jdoe","firstName":"John","lastName":"Doe",
    "email":"jdoe@example.com","phoneNumber":"09123456789",
    "dateOfBirth":"1990-01-01",
    "address":{"addressLine":"123 Main St","barangay":"Poblacion","city":"Manila","province":"Metro Manila","region":"NCR"},
    "password":"secret123","confirmPassword":"secret123"
  }'

# 2. Login as admin (seeded)
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@dojo.com","password":"testPass"}'

# 3. Activate the customer (use customer ID from step 1, admin token from step 2)
curl -X PATCH http://localhost:8080/api/v1/admin/customers/<customerId>/status \
  -H "Authorization: Bearer <adminAccessToken>" \
  -H "Content-Type: application/json" \
  -d '{"newStatus":"ACTIVE"}'

# 4. Login as the customer
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"jdoe@example.com","password":"secret123"}'

# 5. Open an account
curl -X POST http://localhost:8080/api/v1/accounts \
  -H "Authorization: Bearer <customerAccessToken>"

# 6. Activate the account (requires account ID; admin permission)
curl -X PATCH http://localhost:8080/api/v1/admin/accounts/<accountId>/status \
  -H "Authorization: Bearer <adminAccessToken>" \
  -H "Content-Type: application/json" \
  -d '{"newStatus":"ACTIVE"}'

# 7. Deposit (idempotent)
curl -X POST http://localhost:8080/api/v1/transactions/deposit \
  -H "Authorization: Bearer <customerAccessToken>" \
  -H "Content-Type: application/json" \
  -H "Idempotency-Key: deposit-001" \
  -d '{"accountId":"<accountId>","amount":1000.00}'
```

---

## Postman Collection

Use the included collection to exercise the API without manually creating every request. Start the application and configure the collection variables before running the workflows.

A ready-to-import collection is available at:

```
docs/sb_banking_and_transaction_management.postman_collection.json
```

It includes folders for Auth, Users (Admin), Roles & Permissions (Admin), Customers, Accounts, Transactions, Admin Transactions & Entries, Transfers, Transaction Limits (Admin), and Fraud Alerts (Admin). It manages `baseUrl`, `accessToken`, `customerId`, `adminEmail`, and `adminPassword` variables.

---

## Roadmap / Not Yet Exposed

The permissions schema defines several capabilities whose REST endpoints are not implemented yet:

- Fraud rule CRUD (`FRAUD_RULE_*`) — rules are currently seeded via Flyway and evaluated by the detection engine.
- Account statements (`STATEMENT_*`)
- Transaction reversal (`TRANSACTION_REVERSE`)
- Reports and audit logs (`REPORT_*`, `AUDIT_LOG_READ`)
- Transfer approval/rejection/cancellation flows (`TRANSFER_APPROVE`, `TRANSFER_REJECT`, `TRANSFER_CANCEL`)
- Role/user CRUD beyond listing and assignment (`ROLE_CREATE`, `ROLE_UPDATE`, `ROLE_DELETE`, `USER_*` management)
- Statement/report domains and the `REVERSAL` transaction type are represented in enums/schema but have no services or controllers yet.

---

## License

This project is provided for educational and portfolio purposes.
