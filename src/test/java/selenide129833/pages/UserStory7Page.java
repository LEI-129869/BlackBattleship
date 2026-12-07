
package selenide129833.pages;

import com.codeborne.selenide.Condition;
import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;

public class UserStory7Page {

    /** Aguarda o ecrã final de uma partida. */
    public void verifyGameFinished() {
        $x("//*[self::button or self::a][normalize-space()='Play again!']")
                .shouldBe(Condition.visible, Duration.ofSeconds(240));

        $x("//*[self::button or self::a]" +
                "[contains(normalize-space(), 'Leave room')]")
                .shouldBe(Condition.visible);
    }
}

