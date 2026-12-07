package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for UserStoryTest10.
 * Encapsulates navigating to Battleship, opening the tournament creation form,
 * filling in a tournament name, and creating the tournament.
 */
public class UserStory10 {
    private static final String URL = "https://papergames.io/en/";
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By battleshipCard = By.cssSelector(".game-item:nth-child(1) .img-fluid");
    private final By createTournamentButton = By.xpath("//*[self::a or self::button][.//span[contains(normalize-space(), 'Create tournament') or contains(normalize-space(), 'Tournament')]]");
    private final By tournamentNameInput = By.id("tf-name");
    private final By createAndShareButton = By.xpath("//button[contains(normalize-space(), 'Create and share')]");

    /** Creates the page object using the active browser session. */
    public UserStory10(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Opens the Papergames home page and waits until the Battleship card is visible. */
    public void openHomePage() {
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(battleshipCard));
        pause(400);
    }

    /** Clicks on the Battleship game card to open the Battleship page. */
    public void openBattleship() {
        wait.until(ExpectedConditions.elementToBeClickable(battleshipCard)).click();
        pause(500);
    }

    /** Opens the tournament creation panel. */
    public void openCreateTournament() {
        wait.until(ExpectedConditions.elementToBeClickable(createTournamentButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(tournamentNameInput));
        pause(400);
    }

    /** Fills in the tournament name and submits the form. */
    public void createTournament(String tournamentName) {
        WebElement nameField = wait.until(ExpectedConditions.elementToBeClickable(tournamentNameInput));
        nameField.click();
        nameField.clear();
        nameField.sendKeys(tournamentName);
        pause(300);
        wait.until(ExpectedConditions.elementToBeClickable(createAndShareButton)).click();
        pause(500);
    }

    /** Returns whether the tournament page or tournament name field was processed. */
    public boolean isTournamentCreatedOrFormSubmitted() {
        return driver.getCurrentUrl().contains("tournament")
                || !driver.findElements(By.xpath("//*[contains(text(), 'papergames.io/')]")).isEmpty();
    }

    /** Waits briefly to make interactions less instantaneous than a script. */
    private void pause(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("A pausa do teste foi interrompida.", exception);
        }
    }
}
