
package selenide129833.tests;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import selenide129833.pages.UserStory3Page;
import selenide129833.pages.UserStory9Page;

import static com.codeborne.selenide.Selenide.closeWebDriver;

@Epic("BlackBattleship")
@Feature("US9 - Histórico de partidas")
public class UserStory9SelenideTest {

    @Test
    @Description("Valida a página e as colunas do histórico.")
    void UserStoryTest9() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1440x900";

        UserStory3Page game = new UserStory3Page();

        game.openGame();
        game.chooseRobot();
        game.enterUsername("Teste129833");
        game.verifyGameStarted();

        UserStory9Page history = new UserStory9Page();
        history.openHistory();
        history.verifyHistory();
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }
}
