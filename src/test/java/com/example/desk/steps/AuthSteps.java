package com.example.desk.steps;

import com.example.desk.pages.AuthPage;
import com.example.desk.pages.HeaderPage;
import com.example.desk.pages.ProfilePage;
import com.example.desk.utils.DataGenerator;
import com.example.desk.utils.TestData;
import com.example.desk.utils.User;
import com.example.desk.utils.UserService;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class AuthSteps {

    private final AuthPage authPage;
    private final HeaderPage headerPage;
    private final ProfilePage profilePage;
    private final UserService userService;
    private final TestData testData;

    public AuthSteps(AuthPage authPage, HeaderPage headerPage, ProfilePage profilePage,
                     UserService userService, TestData testData) {
        this.authPage = authPage;
        this.headerPage = headerPage;
        this.profilePage = profilePage;
        this.userService = userService;
        this.testData = testData;
    }

    @Given("пользователь открывает страницу регистрации")
    public void openRegistrationPage() {
        authPage.openRegistration();
    }

    @Given("пользователь открывает страницу входа")
    public void openLoginPage() {
        authPage.openLoginPage();
    }

    @Given("существует зарегистрированный пользователь")
    public void createRegisteredUser() {
        User user = userService.registerNewUser();
        testData.setCurrentUser(user);
    }

    @Given("пользователь авторизован в системе")
    public void loginUser() {
        User user = testData.getCurrentUser();
        authPage.openLoginPage().login(user.getEmail(), user.getPassword());
        shouldBeLoggedIn();
    }

    @When("он заполняет форму регистрации валидными данными")
    public void fillRegistrationWithValidData() {
        User user = new User(DataGenerator.uniqueEmail(), DataGenerator.password());
        testData.setCurrentUser(user);
        authPage.fillRegistrationForm(user.getEmail(), user.getPassword());
    }

    @When("он заполняет форму регистрации тем же email")
    public void fillRegistrationWithSameEmail() {
        User user = testData.getCurrentUser();
        authPage.fillRegistrationForm(user.getEmail(), user.getPassword());
    }

    @When("он вводит свои учетные данные")
    public void fillLoginCredentials() {
        User user = testData.getCurrentUser();
        authPage.fillLoginForm(user.getEmail(), user.getPassword());
    }

    @When("нажимает кнопку {string}")
    public void clickButton(String text) {
        $x("//button[contains(text(),'" + text + "')]").shouldBe(visible).click();
    }

    @Then("он видит страницу профиля")
    public void profilePageIsVisible() {
        shouldBeLoggedIn();
    }

    @Then("отображается сообщение об ошибке регистрации")
    public void errorMessageIsVisible() {
        $x("//*[contains(.,'Ошибка') or contains(.,'уже') or contains(.,'Error')]").shouldBe(visible);
    }

    private void shouldBeLoggedIn() {
        $x("//button[contains(text(),'Выйти')]").shouldBe(visible);
    }
}
