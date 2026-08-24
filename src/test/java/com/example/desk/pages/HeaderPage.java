package com.example.desk.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class HeaderPage {

    private final SelenideElement loginButton = $x("//button[contains(text(),'Вход и регистрация')]");
    private final SelenideElement createAdButton = $x("//button[contains(text(),'Разместить объявление')]");

    public HeaderPage openLogin() {
        loginButton.shouldBe(visible).click();
        return this;
    }

    public HeaderPage openCreateAd() {
        createAdButton.shouldBe(visible).click();
        return this;
    }
}