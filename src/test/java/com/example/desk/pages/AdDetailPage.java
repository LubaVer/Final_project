package com.example.desk.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class AdDetailPage {

    private final SelenideElement deleteButton = $x(
            "//button[contains(@class,'buttonSecondary') and contains(text(),'Удалить')]");

    public void clickDelete() {
        deleteButton
                .shouldBe(visible)
                .scrollIntoView(true)
                .click();
    }
}
