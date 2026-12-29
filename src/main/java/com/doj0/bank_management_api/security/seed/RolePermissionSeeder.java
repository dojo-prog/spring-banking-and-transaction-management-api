package com.doj0.bank_management_api.security.seed;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.security.permission.entity.Permission;
import com.doj0.bank_management_api.security.permission.repository.PermissionRepository;
import com.doj0.bank_management_api.security.role.entity.Role;
import com.doj0.bank_management_api.security.role.entity.RolePermission;
import com.doj0.bank_management_api.security.role.entity.RolePermissionId;
import com.doj0.bank_management_api.security.role.repository.RolePermissionRepository;
import com.doj0.bank_management_api.security.role.repository.RoleRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
@ConditionalOnProperty(
    name = "app.seed.role-permissions-enabled",
    havingValue = "true",
    matchIfMissing = true
)
public class RolePermissionSeeder
    implements ApplicationRunner {

    private static final Logger log =
        LoggerFactory.getLogger(RolePermissionSeeder.class);

    private static final Set<String> CUSTOMER_PERMISSIONS = Set.of(
        "ACCOUNT_CREATE",
        "ACCOUNT_READ",
        "ACCOUNT_BALANCE_READ",
        "DEPOSIT_CREATE",
        "DEPOSIT_READ",
        "WITHDRAWAL_CREATE",
        "WITHDRAWAL_READ",
        "TRANSFER_CREATE",
        "TRANSFER_READ",
        "TRANSFER_CANCEL",
        "TRANSACTION_READ",
        "LEDGER_ENTRY_READ",
        "STATEMENT_READ",
        "STATEMENT_DOWNLOAD"
    );

    private static final Set<String> BANK_TELLER_PERMISSIONS = Set.of(
        "CUSTOMER_READ",
        "CUSTOMER_UPDATE",
        "ACCOUNT_CREATE",
        "ACCOUNT_READ",
        "ACCOUNT_UPDATE",
        "ACCOUNT_BALANCE_READ",
        "DEPOSIT_CREATE",
        "DEPOSIT_READ",
        "WITHDRAWAL_CREATE",
        "WITHDRAWAL_READ",
        "TRANSFER_CREATE",
        "TRANSFER_READ",
        "TRANSACTION_READ",
        "LEDGER_TRANSACTION_READ",
        "LEDGER_ENTRY_READ",
        "STATEMENT_READ",
        "STATEMENT_GENERATE",
        "STATEMENT_DOWNLOAD",
        "TRANSACTION_LIMIT_USAGE_READ"
    );

    private static final Set<String> BANK_MANAGER_ADDITIONAL_PERMISSIONS =
        Set.of(
            "CUSTOMER_CREATE",
            "CUSTOMER_VERIFY",
            "CUSTOMER_SUSPEND",
            "CUSTOMER_CLOSE",
            "ACCOUNT_FREEZE",
            "ACCOUNT_UNFREEZE",
            "ACCOUNT_CLOSE",
            "TRANSFER_APPROVE",
            "TRANSFER_REJECT",
            "TRANSACTION_REVERSE",
            "TRANSACTION_LIMIT_CREATE",
            "TRANSACTION_LIMIT_READ",
            "TRANSACTION_LIMIT_UPDATE",
            "TRANSACTION_LIMIT_DELETE",
            "FRAUD_RULE_READ",
            "FRAUD_ALERT_READ",
            "REPORT_TRANSACTION_READ",
            "REPORT_ACCOUNT_READ",
            "REPORT_CUSTOMER_READ",
            "REPORT_FRAUD_READ",
            "AUDIT_LOG_READ"
        );

    private static final Set<String> FRAUD_ANALYST_PERMISSIONS = Set.of(
        "CUSTOMER_READ",
        "ACCOUNT_READ",
        "ACCOUNT_BALANCE_READ",
        "TRANSFER_READ",
        "TRANSACTION_READ",
        "LEDGER_TRANSACTION_READ",
        "LEDGER_ENTRY_READ",
        "FRAUD_RULE_READ",
        "FRAUD_RULE_UPDATE",
        "FRAUD_RULE_ENABLE",
        "FRAUD_RULE_DISABLE",
        "FRAUD_ALERT_READ",
        "FRAUD_ALERT_INVESTIGATE",
        "FRAUD_ALERT_RESOLVE",
        "REPORT_TRANSACTION_READ",
        "REPORT_ACCOUNT_READ",
        "REPORT_CUSTOMER_READ",
        "REPORT_FRAUD_READ",
        "AUDIT_LOG_READ"
    );

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final RolePermissionRepository rolePermissionRepository;

    @Override
    @Transactional
    public void run(
        ApplicationArguments args
    ) {
        Map<String, Role> rolesByName = roleRepository.findAll()
            .stream()
            .collect(Collectors.toMap(Role::getName, Function.identity()));

        Map<String, Permission> permissionsByName =
            permissionRepository.findAll()
                .stream()
                .collect(Collectors.toMap(
                    Permission::getName,
                    Function.identity()
                ));

        Set<RolePermissionId> existingIds = rolePermissionRepository
            .findAll()
            .stream()
            .map(RolePermission::getId)
            .collect(Collectors.toSet());

        Map<String, Set<String>> rolePermissions =
            resolveRolePermissions(permissionsByName.keySet());

        List<RolePermission> toCreate = new ArrayList<>();
        int skipped = 0;

        for (Map.Entry<String, Set<String>> entry
            : rolePermissions.entrySet()) {
            Role role = rolesByName.get(entry.getKey());

            if (role == null) {
                throw new IllegalStateException(
                    "Cannot seed role permissions: role not found: "
                        + entry.getKey()
                );
            }

            for (String permissionName : entry.getValue()) {
                Permission permission =
                    permissionsByName.get(permissionName);

                if (permission == null) {
                    throw new IllegalStateException(
                        "Cannot seed role permissions: permission not found: "
                            + permissionName
                    );
                }

                RolePermissionId id = new RolePermissionId(
                    role.getId(),
                    permission.getId()
                );

                if (!existingIds.add(id)) {
                    skipped++;
                    continue;
                }

                RolePermission rolePermission = new RolePermission();
                rolePermission.setId(id);
                rolePermission.setRole(role);
                rolePermission.setPermission(permission);
                toCreate.add(rolePermission);
            }
        }

        rolePermissionRepository.saveAll(toCreate);

        log.info(
            "Seeded {} role-permission mappings ({} already existed).",
            toCreate.size(),
            skipped
        );
    }

    private static Map<String, Set<String>> resolveRolePermissions(
        Set<String> allPermissionNames
    ) {
        Set<String> managerPermissions = new HashSet<>(
            BANK_TELLER_PERMISSIONS
        );
        managerPermissions.addAll(
            BANK_MANAGER_ADDITIONAL_PERMISSIONS
        );

        Set<String> auditorPermissions = allPermissionNames.stream()
            .filter(name -> name.endsWith("_READ"))
            .collect(Collectors.toCollection(LinkedHashSet::new));

        Map<String, Set<String>> rolePermissions = new LinkedHashMap<>();
        rolePermissions.put("ADMIN", allPermissionNames);
        rolePermissions.put("CUSTOMER", CUSTOMER_PERMISSIONS);
        rolePermissions.put("BANK_TELLER", BANK_TELLER_PERMISSIONS);
        rolePermissions.put(
            "BANK_MANAGER",
            Set.copyOf(managerPermissions)
        );
        rolePermissions.put("FRAUD_ANALYST", FRAUD_ANALYST_PERMISSIONS);
        rolePermissions.put("AUDITOR", auditorPermissions);

        return rolePermissions;
    }
}
