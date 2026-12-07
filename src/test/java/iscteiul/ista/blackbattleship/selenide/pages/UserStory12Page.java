package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Page Object (Selenide + Page Factory) for US12.
 * Encapsulates opening Battleship and interacting with the match mode options.
 */
public class UserStory12Page {
    private static final String URL = "https://papergames.io/en/";

    @FindBy(css = "button.fc-cta-do-not-consent")
    private SelenideElement doNotConsentButton;

    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private SelenideElement battleshipCard;

    @FindBy(xpath = "//button[@type='button' and .//span[normalize-space()='Play vs robot']]")
    private SelenideElement playVsRobotButton;

    @FindBy(xpath = "//button[@type='button' and .//span[normalize-space()='Play with a friend']]")
    private SelenideElement playWithFriendButton;

    @Step("Fechar banner de cookies se estiver visível")
    private void dismissCookiesIfPresent() {
        try {
            doNotConsentButton.should(exist, Duration.ofSeconds(3));
            if (doNotConsentButton.is(visible)) {
                doNotConsentButton.click();
                doNotConsentButton.shouldNotBe(visible);
            }
        } catch (AssertionError ignored) {
            // O cookie não surgiu nesta etapa
        }
    }

    @Step("Abrir a página inicial e rejeitar cookies")
    public UserStory12Page openHome() {
        open(URL);
        dismissCookiesIfPresent();
        battleshipCard.shouldBe(visible);
        return this;
    }

    @Step("Abrir o jogo Battleship e verificar opções de modo de jogo")
    public boolean openBattleshipAndCheckModes() {
        dismissCookiesIfPresent();
        battleshipCard.shouldBe(visible).click();
        sleep(400);
        dismissCookiesIfPresent();
        return playVsRobotButton.is(visible) && playWithFriendButton.is(visible);
    }
}