
package selenide129833.tests;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import selenide129833.pages.UserStory3Page;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Teste Selenide da US3, usando Page Object Model.
 */
@Epic("BlackBattleship")
@Feature("US3 - Iniciar partida")
public class UserStory3SelenideTest {

    @Test
    @Description("Verifica que o jogador consegue iniciar uma partida contra o robot após introduzir o username.")
    void UserStoryTest3() {

        Configuration.browser = "chrome";
        Configuration.browserSize = "1440x900";
        Configuration.timeout = 15000;

        UserStory3Page page = new UserStory3Page();

        page.openGame();
        page.chooseRobot();
        page.enterUsername("Teste129833");
        page.verifyGameStarted();
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }
}

