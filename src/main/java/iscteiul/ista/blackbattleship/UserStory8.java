package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object for UserStoryTest8.
 * Encapsulates opening Battleship, starting a friend invite match, and copying the invite link.
 */
public class UserStory8 {
    private static final String URL = "https://papergames.io/en/";
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By battleshipCard = By.cssSelector(".game-item:nth-child(1) .img-fluid");
    private final By playWithFriendButton = By.xpath("//button[.//span[normalize-space()='Play with a friend']]");
    private final By usernameInput = By.cssSelector("input[formcontrolname='username']");
    private final By submitNicknameButton = By.cssSelector("app-guest-username button[type='submit'], form button[type='submit']");
    private final By copyIcon = By.cssSelector(".fa-copy");
    private final By inviteUrlText = By.xpath("//*[contains(text(), 'papergames.io/')]");

    /** Creates the page object using the active browser session. */
    public UserStory8(WebDriver driver) {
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

    /** Clicks on 'Play with a friend', fills in a guest nickname if prompted, and waits for the invite link. */
    public void openPlayWithFriend() {
        wait.until(ExpectedConditions.elementToBeClickable(playWithFriendButton)).click();
        pause(600);

        List<WebElement> inputs = driver.findElements(usernameInput);
        if (!inputs.isEmpty() && inputs.get(0).isDisplayed()) {
            WebElement input = inputs.get(0);
            input.clear();
            input.sendKeys("David129871");
            pause(300);
            wait.until(ExpectedConditions.elementToBeClickable(submitNicknameButton)).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(usernameInput));
            pause(400);
        }

        wait.until(ExpectedConditions.presenceOfElementLocated(inviteUrlText));
        pause(400);
    }

    /** Clicks the copy button to copy the friend invite link. */
    public void copyInviteLink() {
        List<WebElement> icons = driver.findElements(copyIcon);
        if (!icons.isEmpty()) {
            ((JavascriptExecutor) driver).executeScript(
                    "const btn = arguments[0].closest('button');"
                            + "if (btn) { btn.click(); }"
                            + "else { arguments[0].dispatchEvent(new MouseEvent('click', {bubbles: true})); }",
                    icons.get(0)
            );
        }
        pause(400);
    }

    /** Returns whether the friend invite link is displayed on the page. */
    public boolean isCopyInviteButtonDisplayed() {
        return !driver.findElements(inviteUrlText).isEmpty();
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