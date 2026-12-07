package selenide129833.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ex.ElementNotFound;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;

public class UserStory11Page {

    /** Abre a página inicial de Battleship. */
    public void openGame() {
        open("https://papergames.io/en/battleship");

        $x("//h1[normalize-space()='Battleship Online']")
                .shouldBe(Condition.visible, Duration.ofSeconds(20));

        dismissCookieConsent();
    }

    /** Rejeita os cookies, caso apareça a janela de consentimento. */
    public void dismissCookieConsent() {
        try {
            $("button.fc-cta-do-not-consent")
                    .shouldBe(Condition.visible, Duration.ofSeconds(5))
                    .click();
        } catch (ElementNotFound e) {
            // A janela não apareceu: continuar normalmente.
        }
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


