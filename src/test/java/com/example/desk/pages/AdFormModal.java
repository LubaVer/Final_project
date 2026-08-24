package com.example.desk.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class AdFormModal {

    private final SelenideElement titleInput = $("input[name='name']");
    private final SelenideElement descriptionInput = $("textarea[name='description']");
    private final SelenideElement priceInput = $("input[name='price']");
    private final SelenideElement categoryInput = $("input[name='category']");
    private final SelenideElement cityInput = $("input[name='city']");
    private final SelenideElement submitButton = $("button[type='submit']");
    private final SelenideElement conditionNewLabel = $x("//label[contains(text(),'Новый')]");

    public AdFormModal fillTitle(String title) {
        titleInput.shouldBe(visible).setValue(title);
        return this;
    }

    public AdFormModal fillDescription(String description) {
        descriptionInput.shouldBe(visible).setValue(description);
        return this;
    }

    public AdFormModal fillPrice(String price) {
        priceInput.shouldBe(visible).setValue(price);
        return this;
    }

    public AdFormModal selectCategory(String category) {
        openDropdown(categoryInput);
        $x("//span[contains(text(),'" + category + "')]/parent::button | //button[.//span[contains(text(),'" + category + "')]]")
                .shouldBe(visible)
                .click();
        return this;
    }

    public AdFormModal selectCity(String city) {
        openDropdown(cityInput);
        $x("//span[contains(text(),'" + city + "')]/parent::button | //button[.//span[contains(text(),'" + city + "')]]")
                .shouldBe(visible)
                .click();
        return this;
    }

    public AdFormModal selectNewCondition() {
        conditionNewLabel.shouldBe(visible).click();
        return this;
    }

    public void submit() {
        submitButton.shouldBe(visible).click();
    }

    private void openDropdown(SelenideElement input) {
        input.shouldBe(visible)
                .closest("div")
                .$("button")
                .shouldBe(visible)
                .click();
    }
}
