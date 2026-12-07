package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object for UserStoryTest4.
 * Encapsulates opening Battleship, starting a match against the robot,
 * and viewing the ships before the match begins.
 */
public class UserStory4 {
    private static final String URL = "https://papergames.io/en/";
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By battleshipCard = By.cssSelector(".game-item:nth-child(1) .img-fluid");
    private final By playVsRobotButton = By.xpath("//button[@type='button' and .//span[normalize-space()='Play vs robot']]");
    private final By usernameInput = By.cssSelector("input[formcontrolname='username']");
    private final By submitNicknameButton = By.cssSelector("app-guest-username button[type='submit'], form button[type='submit']");

    /** Creates the page object using the active browser session. */
    public UserStory4(WebDriver driver) {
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

    /** Clicks on 'Play vs robot' and enters a guest nickname if prompted so the match room loads. */
    public void startRobotMatch() {
        wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton)).click();
        pause(600);

        List<WebElement> inputs = driver.findElements(usernameInput);
        if (!inputs.isEmpty() && inputs.get(0).isDisplayed()) {
            WebElement input = inputs.get(0);
            input.clear();
            input.sendKeys("David129871");
            pause(300);
            wait.until(ExpectedConditions.elementToBeClickable(submitNicknameButton)).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(usernameInput));
        }

        wait.until(ExpectedConditions.urlContains("/en/r/"));
        pause(600);
    }

    /** Returns whether the Battleship match room is open so ships can be viewed before starting. */
    public boolean areShipsAndBoardVisible() {
        return driver.getCurrentUrl().contains("/en/r/");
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