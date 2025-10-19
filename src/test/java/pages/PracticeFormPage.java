package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class PracticeFormPage {

    // Локаторы с разными стратегиями
    private final SelenideElement firstNameInput = $("#firstName"); // by id
    private final SelenideElement lastNameInput = $("#lastName"); // by name
    private final SelenideElement emailInput = $("#userEmail"); // by id
    private final SelenideElement genderMaleRadio = $("#gender-radio-1"); // by id
    private final SelenideElement mobileInput = $("#userNumber"); // by id
    private final SelenideElement dateOfBirthInput = $("#dateOfBirthInput"); // by id
    private final SelenideElement subjectsInput = $("#subjectsInput"); // by id
    private final SelenideElement hobbiesSportsCheckbox = $("label[for='hobbies-checkbox-1']"); // by CSS
    private final SelenideElement uploadPictureButton = $("#uploadPicture"); // by id
    private final SelenideElement currentAddressTextarea = $("#currentAddress"); // by id
    private final SelenideElement stateDropdown = $("#state"); // by id
    private final SelenideElement cityDropdown = $("#city"); // by id
    private final SelenideElement submitButton = $("#submit"); // by id

    // Модальное окно результатов
    private final SelenideElement modalDialog = $("#example-modal-sizes-title-lg");
    private final SelenideElement modalTable = $(".modal-body");

    public PracticeFormPage open() {
        com.codeborne.selenide.Selenide.open("/automation-practice-form");
        return this;
    }

    public PracticeFormPage setFirstName(String firstName) {
        firstNameInput.setValue(firstName);
        return this;
    }

    public PracticeFormPage setLastName(String lastName) {
        lastNameInput.setValue(lastName);
        return this;
    }

    public PracticeFormPage setEmail(String email) {
        emailInput.setValue(email);
        return this;
    }

    public PracticeFormPage selectMaleGender() {
        genderMaleRadio.parent().click(); // клик по label
        return this;
    }

    public PracticeFormPage setMobile(String mobile) {
        mobileInput.setValue(mobile);
        return this;
    }

    public PracticeFormPage setDateOfBirth(String date) {
        dateOfBirthInput.click();
        $(".react-datepicker__month-select").selectOption("May");
        $(".react-datepicker__year-select").selectOption("1990");
        $x("//div[text()='15']").click(); // XPath
        return this;
    }

    public PracticeFormPage setSubjects(String subject) {
        subjectsInput.setValue(subject).pressEnter();
        return this;
    }

    public PracticeFormPage selectHobbiesSports() {
        hobbiesSportsCheckbox.click();
        return this;
    }

    public PracticeFormPage setCurrentAddress(String address) {
        currentAddressTextarea.setValue(address);
        return this;
    }

    public PracticeFormPage selectState(String stateName) {
        stateDropdown.click();
        $x(String.format("//div[text()='%s']", stateName)).click();
        return this;
    }

    public PracticeFormPage selectCity(String cityName) {
        cityDropdown.click();
        $x(String.format("//div[text()='%s']", cityName)).click();
        return this;
    }

    public PracticeFormPage submitForm() {
        submitButton.click();
        modalDialog.shouldBe(Condition.visible);
        return this;
    }

    public String getSubmissionResults() {
        return modalTable.getText();
    }
}