package com.example.desk.pages;

import com.codeborne.selenide.SelenideElement;
import com.example.desk.config.Config;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

public class AuthPage {

    private final SelenideElement emailInput = $("input[name='email']");
    private final SelenideElement passwordInput = $("input[name='password']");
    private final SelenideElement noAccountButton = $x("//button[contains(text(),'Нет аккаунта')]");
    private final SelenideElement loginSubmitButton = $x("//button[contains(text(),'Войти')]");
    private final SelenideElement registerSubmitButton = $x("//button[contains(text(),'Создать аккаунт')]");
    private final SelenideElement alreadyHaveAccountButton = $x("//button[contains(text(),'Уже есть аккаунт')]");
    private final SelenideElement repeatPasswordInput = $x("//input[@placeholder='Повторите пароль']");

    public AuthPage openLoginPage() {
        open(Config.BASE_URL+"/login");
        emailInput.shouldBe(visible);
        return this;
    }

    public AuthPage openRegistration() {
        openLoginPage();
        noAccountButton.shouldBe(visible).click();
        repeatPasswordInput.shouldBe(visible);
        return this;
    }

    public AuthPage fillRegistrationForm(String email, String password) {
        emailInput.shouldBe(visible).setValue(email);
        passwordInput.setValue(password);
        repeatPasswordInput.setValue(password);
        return this;
    }

    public AuthPage submitRegistration() {
        registerSubmitButton.shouldBe(visible).click();
        return this;
    }

    public AuthPage register(String email, String password) {
        return fillRegistrationForm(email, password).submitRegistration();
    }

    public AuthPage fillLoginForm(String email, String password) {
        emailInput.shouldBe(visible).setValue(email);
        passwordInput.setValue(password);
        return this;
    }

    public AuthPage submitLogin() {
        loginSubmitButton.shouldBe(visible).click();
        return this;
    }

    public AuthPage login(String email, String password) {
        return fillLoginForm(email, password).submitLogin();
    }

}