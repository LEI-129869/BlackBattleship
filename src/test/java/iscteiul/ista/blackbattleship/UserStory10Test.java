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
 * JUnit test for UserStoryTest10.
 * Verifies that a player can open the tournament menu, enter a name, and create a tournament.
 */
public class UserStory10Test {
    private WebDriver driver;
    private UserStory10 page;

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

        page = new UserStory10(driver);
    }

    /** Closes the browser after each test. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Checks that creating a tournament navigates to the tournament lobby. */
    @Test
    void shouldCreateTournament() {
        page.openHomePage();
        page.openBattleship();
        page.openCreateTournament();
        page.createTournament("Torneio David 129871");
        assertTrue(page.isTournamentCreatedOrFormSubmitted(), "O torneio deveria ter sido criado.");
    }
}
