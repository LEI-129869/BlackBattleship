
package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da US9.
 * Valida o acesso e a estrutura do histórico.
 */
public class UserStory9Test {

    private WebDriver driver;
    private UserStory9 history;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        history = new UserStory9(driver);
    }

    @Test
    void UserStoryTest9() {
        // Criar uma sessão de jogador sem conta registada.
        UserStory3 game = new UserStory3(driver);
        game.open();
        game.chooseRobot();
        game.enterUsername("Teste129833");

        assertTrue(
                game.isGameStarted(),
                "O jogo deveria iniciar antes de consultar o histórico."
        );

        history.openHistory();

        assertTrue(
                history.isHistoryDisplayed(),
                "A página History deveria estar visível."
        );

        assertTrue(
                history.hasHistoryColumns(),
                "O histórico deveria apresentar Players, Result e Game."
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

