package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for UserStoryTest12.
 * Encapsulates navigating to Papergames, opening Battleship, and viewing the game rules.
 */
public class UserStory12 {
    private static final String URL = "https://papergames.io/en/";
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By battleshipCard = By.cssSelector(".game-item:nth-child(1) .img-fluid");
    private final By rulesHeading = By.xpath("//h2[contains(.,'Rules of Battleship game online')]");

    /** Creates the page object using the active browser session. */
    public UserStory12(WebDriver driver) {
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

    /** Scrolls down to the game instructions section and clicks the rules heading. */
    public void viewGameRules() {
        WebElement heading = wait.until(ExpectedConditions.presenceOfElementLocated(rulesHeading));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", heading);
        pause(400);
        wait.until(ExpectedConditions.elementToBeClickable(heading)).click();
        pause(400);
    }

    /** Returns whether the Battleship rules heading is displayed on the page. */
    public boolean areRulesDisplayed() {
        return !driver.findElements(rulesHeading).isEmpty()
                && driver.findElement(rulesHeading).isDisplayed();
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
