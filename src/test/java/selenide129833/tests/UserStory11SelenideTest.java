
package selenide129833.tests;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import selenide129833.pages.UserStory11Page;

import static com.codeborne.selenide.Selenide.closeWebDriver;

@Epic("BlackBattleship")
@Feature("US11 - Consulta de torneios")
public class UserStory11SelenideTest {

    @Test
    @Description("Verifica que o acesso aos torneios exige autenticação.")
    void UserStoryTest11() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1440x900";

        UserStory11Page tournaments = new UserStory11Page();

        tournaments.openGame();
        tournaments.openTournaments();
        tournaments.verifyAuthenticationRequired();
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }
}
