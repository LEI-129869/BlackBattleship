
package selenide129833.tests;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import selenide129833.pages.UserStory3Page;
import selenide129833.pages.UserStory7Page;

import static com.codeborne.selenide.Selenide.closeWebDriver;

@Epic("BlackBattleship")
@Feature("US7 - Fim da partida")
public class UserStory7SelenideTest {

    @Test
    @Timeout(300)
    @Description("Verifica a apresentação do ecrã final da partida.")
    void UserStoryTest7() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1440x900";

        UserStory3Page game = new UserStory3Page();

        game.openGame();
        game.chooseRobot();
        game.enterUsername("Teste129833");

        new UserStory7Page().verifyGameFinished();
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }
}
