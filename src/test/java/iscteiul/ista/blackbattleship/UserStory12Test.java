package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * JUnit test for UserStoryTest12.
 * Verifies that the player can access and view the Battleship game rules.
 */
public class UserStory12Test {
    private WebDriver driver;
    private UserStory12 page;

    /** Starts a fresh Chrome session and dismisses the cookie banner before each test. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://papergames.io/en/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement doNotConsent = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("button.fc-cta-do-not-consent")
                )
        );
        doNotConsent.click();

        page = new UserStory12(driver);
    }

    /** Closes the browser after each test. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Checks that navigating to Battleship displays the rules section. */
    @Test
    void shouldDisplayBattleshipGameRules() {
        page.openHomePage();
        page.openBattleship();
        page.viewGameRules();
        assertTrue(page.areRulesDisplayed(), "As regras do jogo Battleship deveriam estar visíveis.");
    }
}
