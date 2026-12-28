package com.doj0.bank_management_api.common.util;

import java.security.SecureRandom;
import java.util.function.Predicate;

public final class RandomNumberGenerator {

    private static final SecureRandom RANDOM = new SecureRandom();

    private RandomNumberGenerator() {}

    public static String generateUniqueNumber(
        int length,
        Predicate<String> exists
    ) {
        String number;

        do {
            StringBuilder builder = new StringBuilder(length);

            builder.append(RANDOM.nextInt(9) + 1);

            for (int i = 1; i < length; i++) {
                builder.append(RANDOM.nextInt(10));
            }

            number = builder.toString();

        } while (exists.test(number));

        return number;
    }
}