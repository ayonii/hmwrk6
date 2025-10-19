package utils;

import com.github.javafaker.Faker;
import java.time.Duration;
import java.util.Locale;

public class RandomDataGenerator {
    private static final Faker faker = new Faker(new Locale("en"));

    public static String firstName() {
        return faker.name().firstName();
    }

    public static String lastName() {
        return faker.name().lastName();
    }

    public static String email() {
        return faker.internet().emailAddress();
    }

    public static String mobile() {
        return String.valueOf(faker.number().numberBetween(1000000000L, 9999999999L));
    }

    public static String address() {
        return faker.address().fullAddress().replace("\n", " ");
    }
}