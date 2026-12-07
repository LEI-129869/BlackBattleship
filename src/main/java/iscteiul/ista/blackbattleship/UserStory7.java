
package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da US7 - Apresentação do final da partida.
 */
public class UserStory7 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By playAgainButton = By.xpath(
            "//button[normalize-space()='Play again!'] | " +
                    "//*[self::button or self::a]" +
                    "[normalize-space()='Play again!']"
    );

    private final By leaveRoomButton = By.xpath(
            "//*[self::button or self::a]" +
                    "[contains(normalize-space(), 'Leave room')]"
    );

    public UserStory7(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(240)
        );
    }

    /**
     * Aguarda o fim natural da partida contra o robot.
     */
    public void waitForGameEnd() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                playAgainButton
        ));
    }

    /**
     * Confirma que o ecrã final apresenta ações de continuação.
     */
    public boolean isFinalScreenDisplayed() {
        return !driver.findElements(playAgainButton).isEmpty()
                && !driver.findElements(leaveRoomButton).isEmpty();
    }
}
