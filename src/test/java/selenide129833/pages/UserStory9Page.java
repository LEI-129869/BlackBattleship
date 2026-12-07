
package selenide129833.pages;

import com.codeborne.selenide.Condition;
import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;

public class UserStory9Page {

    /** Abre a página de histórico. */
    public void openHistory() {
        open("https://papergames.io/en/match-history");
    }

    /** Verifica o título e as colunas da tabela. */
    public void verifyHistory() {
        $x("//*[self::h1 or self::h2][normalize-space()='History']")
                .shouldBe(Condition.visible, Duration.ofSeconds(20));

        $x("//*[normalize-space()='Players']")
                .shouldBe(Condition.visible);

        $x("//*[normalize-space()='Result']")
                .shouldBe(Condition.visible);

        $x("//*[normalize-space()='Game']")
                .shouldBe(Condition.visible);
    }
}

