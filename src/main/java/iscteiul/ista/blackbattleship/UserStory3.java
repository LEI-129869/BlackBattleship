
package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object para a US3:
 * iniciar o jogo depois de definir o username.
 */
public class UserStory3 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By playRobot = By.xpath(
            "//button[@type='button' and .//span[text()='Play vs robot']]"
    );

    private final By usernameInput =
            By.cssSelector("input[formcontrolname='username']");

    private final By continueButton = By.xpath(
            "//button[@type='submit' and normalize-space()='Continue']"
    );

    private final By gameBoard =
            By.cssSelector("table.table-board");

    public UserStory3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void open() {
        driver.get("https://papergames.io/en/battleship");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[normalize-space()='Battleship Online']")
        ));

        // Rejeitar consentimento, caso o botão esteja presente.
        for (WebElement button : driver.findElements(
                By.cssSelector("button.fc-cta-do-not-consent"))) {
            if (button.isDisplayed()) {
                button.click();
                break;
            }
        }
    }

    public void chooseRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(
                playRobot
        )).click();
    }

    public void enterUsername(String username) {
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(usernameInput)
        );

        input.clear();
        input.sendKeys(username);

        wait.until(ExpectedConditions.elementToBeClickable(
                continueButton
        )).click();
    }

    public boolean isGameStarted() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                gameBoard
        ));
        return driver.findElements(gameBoard).stream()
                .anyMatch(WebElement::isDisplayed);
    }
}
