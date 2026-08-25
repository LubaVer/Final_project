package com.example.desk.config;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class TestContext {

    @Before(order = 0)
    public void setUp() {
        Configuration.baseUrl = Config.BASE_URL;
        Configuration.browser = Config.BROWSER;
        Configuration.headless = Config.HEADLESS;
        Configuration.timeout = Config.TIMEOUT_MS;
        Configuration.pageLoadTimeout = 30000;
        Configuration.screenshots = true;
        Configuration.savePageSource = true;

        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true));
    }

    @After(order = 0)
    public void tearDown() {
        Selenide.closeWebDriver();
    }
}
