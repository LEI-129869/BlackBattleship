
package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da US11.
 * Verifica a proteção de acesso aos torneios.
 */
public class UserStory11Test {

    private WebDriver driver;
    private UserStory11 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory11(driver);
    }

    @Test
    void UserStoryTest11() {
        page.open();
        page.openMyTournaments();

        assertTrue(
                page.authenticationIsRequired(),
                "A consulta dos torneios deve exigir autenticação."
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

