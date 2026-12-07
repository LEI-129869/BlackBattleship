
package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da US9 - Consultar histórico de partidas.
 */
public class UserStory9 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By historyTitle = By.xpath(
            "//h1[normalize-space()='History'] | " +
                    "//h2[normalize-space()='History']"
    );

    private final By playersColumn = By.xpath(
            "//*[normalize-space()='Players']"
    );

    private final By resultColumn = By.xpath(
            "//*[normalize-space()='Result']"
    );

    private final By gameColumn = By.xpath(
            "//*[normalize-space()='Game']"
    );

    public UserStory9(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(20)
        );
    }

    public void openHistory() {
        driver.get("https://papergames.io/en/match-history");
    }

    public boolean isHistoryDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(historyTitle)
        ).isDisplayed();
    }

    public boolean hasHistoryColumns() {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(playersColumn)
        );

        return !driver.findElements(resultColumn).isEmpty()
                && !driver.findElements(gameColumn).isEmpty();
    }
}

