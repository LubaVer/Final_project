package com.example.desk.pages;

import com.codeborne.selenide.SelenideElement;
import com.example.desk.config.Config;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

public class HomePage {

    private final SelenideElement searchInput = $("input[name='name']");
    private final SelenideElement categoryInput = $("input[name='category']");
    private final SelenideElement categoryDropdownArrow = categoryInput
            .closest(".dropDownMenu_dropMenu__sBxhz")
            .$("button.dropDownMenu_arrowDown__pfGL1");
    private final SelenideElement submitButton = $("button[type='submit']");

    public HomePage openPage() {
        open(Config.BASE_URL + "/");
        searchInput.shouldBe(visible);
        return this;
    }

    public HomePage searchByTitle(String title) {
        selectCategory("Книги");
        searchInput.shouldBe(visible).setValue(title);
        submitButton.shouldBe(visible).click();
        return this;
    }

    public HomePage selectCategory(String category) {
        categoryDropdownArrow.shouldBe(visible).click();
        $x("//button[contains(@class,'dropDownMenu_btn__o8ARs')]//span[contains(text(),'" + category + "')]/parent::button")
                .shouldBe(visible)
                .click();
        return this;
    }
}
