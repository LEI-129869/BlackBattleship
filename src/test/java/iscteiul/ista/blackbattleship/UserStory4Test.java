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
 * JUnit test for UserStoryTest4.
 * Verifies that starting a match against the robot displays the board and ships before the game starts.
 */
public class UserStory4Test {
    private WebDriver driver;
    private UserStory4 page;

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

        page = new UserStory4(driver);
    }

    /** Closes the browser after each test. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Checks that starting a game vs robot renders the board and ships. */
    @Test
    void shouldDisplayShipsBeforeMatchStarts() {
        page.openHomePage();
        page.openBattleship();
        page.startRobotMatch();
        assertTrue(page.areShipsAndBoardVisible(), "O tabuleiro e os navios deveriam estar visíveis antes do início da partida.");
    }
}
