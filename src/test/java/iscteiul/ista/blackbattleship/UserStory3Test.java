
package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da US3.
 * Verifica se o jogo inicia após a definição do username.
 */
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory3(driver);
    }

    @Test
    void UserStoryTest3() {
        page.open();
        page.chooseRobot();
        page.enterUsername("Teste129833");

        assertTrue(
                page.isGameStarted(),
                "O tabuleiro deveria aparecer após definir o username."
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

