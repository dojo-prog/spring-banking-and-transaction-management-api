package com.doj0.bank_management_api.security.seed;

import java.time.LocalDate;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.doj0.bank_management_api.common.util.RandomNumberGenerator;
import com.doj0.bank_management_api.customer.entity.Customer;
import com.doj0.bank_management_api.customer.entity.CustomerAddress;
import com.doj0.bank_management_api.customer.enums.CustomerStatus;
import com.doj0.bank_management_api.customer.repository.CustomerAddressRepository;
import com.doj0.bank_management_api.customer.repository.CustomerRepository;
import com.doj0.bank_management_api.security.role.entity.Role;
import com.doj0.bank_management_api.security.role.repository.RoleRepository;
import com.doj0.bank_management_api.security.user.entity.User;
import com.doj0.bank_management_api.security.user.entity.UserRole;
import com.doj0.bank_management_api.security.user.entity.UserRoleId;
import com.doj0.bank_management_api.security.user.enums.UserStatus;
import com.doj0.bank_management_api.security.user.repository.UserRepository;
import com.doj0.bank_management_api.security.user.repository.UserRoleRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
@ConditionalOnProperty(
    name = "app.seed.users-enabled",
    havingValue = "true",
    matchIfMissing = true
)
public class UserSeeder implements ApplicationRunner {

    private static final Logger log =
        LoggerFactory.getLogger(UserSeeder.class);

    private static final String SEED_PASSWORD = "testPass";
    private static final String EMAIL_DOMAIN = "@dojo.com";

    private static final List<SeedUser> SEED_USERS = List.of(
        new SeedUser("ADMIN", "admin"),
        new SeedUser("CUSTOMER", "customer"),
        new SeedUser("BANK_TELLER", "teller"),
        new SeedUser("BANK_MANAGER", "manager"),
        new SeedUser("FRAUD_ANALYST", "fraudanalyst"),
        new SeedUser("AUDITOR", "auditor")
    );

    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;
    private final RoleRepository roleRepository;
    private final CustomerRepository customerRepository;
    private final CustomerAddressRepository customerAddressRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(
        ApplicationArguments args
    ) {
        int created = 0;
        int skipped = 0;

        for (SeedUser seedUser : SEED_USERS) {
            String username = seedUser.username();
            String email = username + EMAIL_DOMAIN;

            if (userRepository.existsByEmail(email)
                || userRepository.existsByUsername(username)) {
                skipped++;
                log.debug(
                    "Skipping seed user {}: user already exists.",
                    email
                );
                continue;
            }

            Role role = roleRepository.findByName(seedUser.roleName())
                .orElseThrow(() -> new IllegalStateException(
                    "Cannot seed users: role not found: "
                        + seedUser.roleName()
                ));

            Customer customer = null;
            if ("CUSTOMER".equals(seedUser.roleName())) {
                customer = createCustomer(email);
            }

            User user = new User();
            user.setUsername(username);
            user.setEmail(email);
            user.setPasswordHash(passwordEncoder.encode(SEED_PASSWORD));
            user.setStatus(UserStatus.ACTIVE);
            user.setCustomer(customer);

            User savedUser = userRepository.save(user);

            UserRole userRole = new UserRole();
            userRole.setId(
                new UserRoleId(savedUser.getId(), role.getId())
            );
            userRole.setUser(savedUser);
            userRole.setRole(role);

            userRoleRepository.save(userRole);

            created++;
            log.info(
                "Seeded user {} with role {}.",
                email,
                role.getName()
            );
        }

        log.info(
            "Seeded {} users ({} already existed).",
            created,
            skipped
        );
    }

    private Customer createCustomer(String email) {
        CustomerAddress address = new CustomerAddress();
        address.setAddressLine("123 Test Street");
        address.setBarangay("Test Barangay");
        address.setCity("Test City");
        address.setProvince("Test Province");
        address.setRegion("Test Region");

        CustomerAddress savedAddress = customerAddressRepository.save(
            address
        );

        Customer customer = new Customer();
        customer.setCustomerNumber(
            RandomNumberGenerator.generateUniqueNumber(
                12,
                customerRepository::existsByCustomerNumber
            )
        );
        customer.setFirstName("Test");
        customer.setLastName("Customer");
        customer.setEmail(email);
        customer.setPhoneNumber("09000000000");
        customer.setDateOfBirth(LocalDate.of(1990, 1, 1));
        customer.setAddress(savedAddress);
        customer.setStatus(CustomerStatus.ACTIVE);

        return customerRepository.save(customer);
    }

    private record SeedUser(
        String roleName,
        String username
    ) {}
}
