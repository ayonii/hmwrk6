package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.logevents.SelenideLogger;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import pages.PracticeFormPage;
import utils.RandomDataGenerator;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import static org.assertj.core.api.Assertions.assertThat;

public class PracticeFormTest {

    @BeforeAll
    static void setUp() {

        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000; // глобальный таймаут
        Configuration.pageLoadTimeout = 60000;
        Configuration.baseUrl = "https://demoqa.com";
        Configuration.headless = true;
    }

    @Test
    void fillFormSuccessfullyTest() {
        String firstName = RandomDataGenerator.firstName();
        String lastName = RandomDataGenerator.lastName();
        String email = RandomDataGenerator.email();
        String mobile = RandomDataGenerator.mobile();
        String address = RandomDataGenerator.address();

        String actualResult = new PracticeFormPage()
                .open()
                .setFirstName(firstName)
                .setLastName(lastName)
                .setEmail(email)
                .selectMaleGender()
                .setMobile(mobile)
                .setDateOfBirth("15 May 1990")
                .setSubjects("Maths")
                .selectHobbiesSports()
                .setCurrentAddress(address)
                .selectState("NCR")
                .selectCity("Delhi")
                .submitForm()
                .getSubmissionResults();

        assertThat(actualResult).contains(firstName, lastName, email, mobile, "Maths", "Sports", address, "NCR", "Delhi");
    }

    // Дополнительное задание: явное ожидание + изменение таймаута
    @Test
    void explicitWaitExample() {
        Configuration.timeout = 10000; // увеличим глобальный таймаут

        new PracticeFormPage().open();

        // Явное ожидание (например, ждём, пока поле появится)
        $("#firstName").shouldBe(Condition.visible, Duration.ofMillis(Configuration.timeout));
    }
}