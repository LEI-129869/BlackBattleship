
package selenide129833.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ex.ElementNotFound;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;

/**
 * Page Object da US3:
 * Iniciar uma partida após definir o username.
 */
public class UserStory3Page {

    /** Abre a página inicial do Battleship. */
    public void openGame() {
        open("https://papergames.io/en/battleship");

        $x("//h1[normalize-space()='Battleship Online']")
                .shouldBe(Condition.visible, Duration.ofSeconds(20));

        dismissCookieConsent();
    }

    /** Rejeita a janela de cookies, caso apareça. */
    public void dismissCookieConsent() {
        try {
            $("button.fc-cta-do-not-consent")
                    .shouldBe(Condition.visible, Duration.ofSeconds(5))
                    .click();
        } catch (ElementNotFound e) {
            // A janela não apareceu: continuar normalmente.
        }
    }

    /** Seleciona o modo de jogo contra o robot. */
    public void chooseRobot() {
        dismissCookieConsent();

        $x("//button[@type='button' and .//span[text()='Play vs robot']]")
                .shouldBe(Condition.visible, Duration.ofSeconds(30))
                .shouldBe(Condition.enabled)
                .click();

        // Confirma que o formulário do username apareceu.
        $("input[formcontrolname='username']")
                .shouldBe(Condition.visible, Duration.ofSeconds(20));
    }

    /** Introduz o username e inicia a partida. */
    public void enterUsername(String username) {
        $("input[formcontrolname='username']")
                .shouldBe(Condition.visible)
                .setValue(username);

        $x("//button[@type='submit' and normalize-space()='Continue']")
                .shouldBe(Condition.enabled)
                .click();
    }

    /** Verifica que o tabuleiro de jogo está disponível. */
    public void verifyGameStarted() {
        $("table.table-board")
                .shouldBe(Condition.visible, Duration.ofSeconds(30));
    }
}


