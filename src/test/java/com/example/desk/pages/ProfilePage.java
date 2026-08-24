package com.example.desk.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

public class ProfilePage {

    private final SelenideElement profileTitle = $x("//*[contains(text(),'Мой профиль')]");

    public ProfilePage openPage() {
        open("/profile");
        return this;
    }

    public SelenideElement adCardByTitle(String title) {
        return $x("//h2[normalize-space(text())='" + title + "']/ancestor::div[contains(@class,'card')]");
    }

    public void openAdDetailPage(String title) {
        adCardByTitle(title)
                .shouldBe(visible)
                .click();
    }

    public void clickEditForAd(String title) {
        adCardByTitle(title)
                .$(".editButton")
                .shouldBe(visible)
                .click();
    }
}
