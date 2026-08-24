package com.example.desk.steps;

import com.example.desk.pages.AdDetailPage;
import com.example.desk.pages.AdFormModal;
import com.example.desk.pages.HeaderPage;
import com.example.desk.pages.HomePage;
import com.example.desk.pages.ProfilePage;
import com.example.desk.utils.DataGenerator;
import com.example.desk.utils.TestData;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class AdSteps {

    private final HeaderPage headerPage;
    private final ProfilePage profilePage;
    private final AdDetailPage adDetailPage;
    private final AdFormModal adFormModal;
    private final HomePage homePage;
    private final TestData testData;

    public AdSteps(HeaderPage headerPage, ProfilePage profilePage, AdDetailPage adDetailPage,
                   AdFormModal adFormModal, HomePage homePage, TestData testData) {
        this.headerPage = headerPage;
        this.profilePage = profilePage;
        this.adDetailPage = adDetailPage;
        this.adFormModal = adFormModal;
        this.homePage = homePage;
        this.testData = testData;
    }

    @Given("у пользователя есть объявление")
    public void userHasAd() {
        headerPage.openCreateAd();
        fillAdFields();
        adFormModal.submit();
    }

    @When("он открывает форму создания объявления")
    public void openCreateAdForm() {
        headerPage.openCreateAd();
    }

    @When("заполняет поля объявления")
    public void fillAdFields() {
        testData.setAdTitle(DataGenerator.adTitle());
        testData.setAdDescription(DataGenerator.adDescription());
        testData.setAdPrice(DataGenerator.price());

        adFormModal
                .fillTitle(testData.getAdTitle())
                .fillDescription(testData.getAdDescription())
                .fillPrice(testData.getAdPrice())
                .selectCategory("Книги")
                .selectNewCondition()
                .selectCity("Москва");
    }

    @When("нажимает кнопку размещения объявления")
    public void submitAdForm() {
        adFormModal.submit();
    }

    @When("он открывает список своих объявлений")
    public void openMyAds() {
        profilePage.openPage();
    }

    @When("он открывает главную страницу")
    public void openHomePage() {
        homePage.openPage();
    }

    @When("ищет созданное объявление на главной странице")
    public void searchAdOnHomePage() {
        homePage.searchByTitle(testData.getAdTitle());
    }

    @When("открывает найденное объявление на главной странице")
    public void openFoundAdOnHomePage() {
        profilePage.adCardByTitle(testData.getAdTitle())
                .shouldBe(com.codeborne.selenide.Condition.visible)
                .click();
    }

    @When("открывает страницу созданного объявления")
    public void openAdDetailPage() {
        profilePage.openAdDetailPage(testData.getAdTitle());
    }

    @When("нажимает \"Редактировать\" у созданного объявления")
    public void clickEditAd() {
        profilePage.clickEditForAd(testData.getAdTitle());
    }

    @When("изменяет данные объявления")
    public void editAdFields() {
        testData.setAdTitle(DataGenerator.adTitle() + " отредактировано");
        testData.setAdPrice(String.valueOf(Integer.parseInt(testData.getAdPrice()) + 100));
        adFormModal
                .fillTitle(testData.getAdTitle())
                .fillPrice(testData.getAdPrice());
    }

    @When("сохраняет изменения")
    public void saveAdChanges() {
        adFormModal.submit();
    }

    @When("нажимает \"Удалить\" у созданного объявления")
    public void clickDeleteAd() {
        adDetailPage.clickDelete();
    }

    @Then("объявление отображается в списке {string}")
    public void adIsVisibleInList(String tabName) {
        profilePage.openPage();
        $x("//*[contains(text(),'" + testData.getAdTitle() + "')]").shouldBe(visible);
    }

    @Then("в объявлении отображаются новые данные")
    public void adDisplaysNewData() {
        profilePage.openPage();
        $x("//*[contains(text(),'" + testData.getAdTitle() + "')]").shouldBe(visible);
        $x("//*[contains(translate(normalize-space(text()),' ',''),'" + testData.getAdPrice() + "')]").shouldBe(visible);
    }

    @Then("объявление отсутствует в списке {string}")
    public void adIsNotVisibleInList(String tabName) {
        profilePage.openPage();
        $x("//*[contains(text(),'" + testData.getAdTitle() + "')]").shouldNotBe(visible);
    }
}
