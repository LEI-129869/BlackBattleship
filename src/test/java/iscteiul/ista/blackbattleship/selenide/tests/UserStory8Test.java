package iscteiul.ista.blackbattleship.selenide.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.selenide.pages.UserStory8Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Selenide JUnit test for US8 (create match with a friend). */
public class UserStory8Test {

    @BeforeAll
    static void setUpAll() {
        Configuration.browser = "chrome";
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        Configuration.browserCapabilities = options;
        Configuration.timeout = 10_000;
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide());
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    @Test
    @DisplayName("US8 - Criar sala de partida com amigo")
    void shouldCreateFriendMatchRoom() {
        UserStory8Page us8 = page(UserStory8Page.class);
        us8.openHomePage().openBattleship().createFriendMatch();
        assertTrue(us8.isFriendRoomCreated(), "A sala de convite com amigo deveria ter sido criada.");
    }
}
