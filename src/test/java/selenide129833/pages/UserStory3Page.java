
package selenide129833.pages;

import com.codeborne.selenide.Condition;

import static com.codeborne.selenide.Selenide.*;

import java.time.Duration;

/**
 * Page Object da US3: iniciar partida após definir o username.
 */
public class UserStory3Page {

    public void openGame() {
        open("https://papergames.io/en/battleship");

        $x("//h1[normalize-space()='Battleship Online']")
                .shouldBe(Condition.visible, Duration.ofSeconds(20));

        dismissCookieConsent();
    }


    public void chooseRobot() {
        $x("//button[@type='button' and .//span[text()='Play vs robot']]")
                .shouldBe(Condition.enabled)
                .click();
    }

    public void enterUsername(String username) {
        $("input[formcontrolname='username']")
                .shouldBe(Condition.visible)
                .setValue(username);

        $x("//button[@type='submit' and normalize-space()='Continue']")
                .click();
    }

    public void verifyGameStarted() {
        $("table.table-board")
                .shouldBe(Condition.visible, Duration.ofSeconds(30));
    }

    public void dismissCookieConsent() {
        com.codeborne.selenide.Selenide.executeJavaScript("""
        const button = document.querySelector(
            'button.fc-cta-do-not-consent'
        );
        if (button) button.click();
    """);
    }
}

