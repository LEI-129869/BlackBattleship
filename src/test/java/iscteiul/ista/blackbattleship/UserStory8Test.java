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
 * JUnit test for UserStoryTest8.
 * Verifies that the player can start a match with a friend and copy the invite link.
 */
public class UserStory8Test {
    private WebDriver driver;
    private UserStory8 page;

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

        page = new UserStory8(driver);
    }

    /** Closes the browser after each test. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Checks that opening 'Play with a friend' displays and clicks the copy invite link button. */
    @Test
    void shouldCopyFriendInviteLink() {
        page.openHomePage();
        page.openBattleship();
        page.openPlayWithFriend();
        page.copyInviteLink();
        assertTrue(page.isCopyInviteButtonDisplayed(), "O botão de copiar o link de convite deveria estar visível.");
    }
}
