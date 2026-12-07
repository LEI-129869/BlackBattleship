
package selenide129833.pages;

import com.codeborne.selenide.Condition;
import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;

public class UserStory11Page {

    /** Abre a página inicial de Battleship. */
    public void openGame() {
        open("https://papergames.io/en/battleship");
    }

    /** Rejeita o consentimento, caso a janela apareça. */
    public void dismissCookieConsent() {
        executeJavaScript("""
            const button = document.querySelector(
                'button.fc-cta-do-not-consent'
            );
            if (button) button.click();
            """);
    }

    /** Acede à secção My tournaments. */
    public void openTournaments() {
        dismissCookieConsent();

        $x("//*[normalize-space()='My tournaments']")
                .shouldBe(Condition.visible, Duration.ofSeconds(20))
                .click();
    }

    /** Verifica que o acesso exige autenticação. */
    public void verifyAuthenticationRequired() {
        $x("//*[normalize-space()='You are not authenticated']")
                .shouldBe(Condition.visible, Duration.ofSeconds(20));
    }
}

