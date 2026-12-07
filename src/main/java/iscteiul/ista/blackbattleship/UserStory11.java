
package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da US11 - Consulta dos torneios.
 * Cenário: acesso sem autenticação.
 */
public class UserStory11 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By myTournaments = By.xpath(
            "//*[normalize-space()='My tournaments']"
    );

    private final By authenticationMessage = By.xpath(
            "//*[normalize-space()='You are not authenticated']"
    );

    public UserStory11(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void open() {
        driver.get("https://papergames.io/en/battleship");
    }

    public void openMyTournaments() {
        wait.until(ExpectedConditions.elementToBeClickable(
                myTournaments
        )).click();
    }

    public boolean authenticationIsRequired() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                authenticationMessage
        )).isDisplayed();
    }
}

