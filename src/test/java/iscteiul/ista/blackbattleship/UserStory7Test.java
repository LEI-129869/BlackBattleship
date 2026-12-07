
package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da US7.
 * Verifica a apresentação do ecrã final da partida.
 */
public class UserStory7Test {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    @Timeout(300)
    void UserStoryTest7() {
        UserStory3 game = new UserStory3(driver);
        UserStory7 result = new UserStory7(driver);

        game.open();
        game.chooseRobot();
        game.enterUsername("Teste129833");

        assertTrue(
                game.isGameStarted(),
                "A partida deveria iniciar corretamente."
        );

        // Aguardar que a partida termine naturalmente.
        result.waitForGameEnd();

        assertTrue(
                result.isFinalScreenDisplayed(),
                "O fim da partida deve apresentar " +
                        "Play again e Leave room."
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

