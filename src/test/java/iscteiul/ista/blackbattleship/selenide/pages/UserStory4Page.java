package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Page Object (Selenide + Page Factory) for US4.
 * Encapsulates opening Battleship, starting a match against the robot,
 * and verifying the match room URL before the match starts.
 */
public class UserStory4Page {
    private static final String URL = "https://papergames.io/en/";

    @FindBy(css = "button.fc-cta-do-not-consent")
    private SelenideElement doNotConsentButton;

    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private SelenideElement battleshipCard;

    @FindBy(xpath = "//button[@type='button' and .//span[normalize-space()='Play vs robot']]")
    private SelenideElement playVsRobotButton;

    @FindBy(css = "input[formcontrolname='username']")
    private SelenideElement usernameInput;

    @FindBy(css = "app-guest-username button[type='submit'], form button[type='submit'], button[type='submit']")
    private SelenideElement submitNicknameButton;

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
    public UserStory4Page openHomePage() {
        open(URL);
        dismissCookiesIfPresent();
        battleshipCard.shouldBe(visible);
        return this;
    }

    @Step("Abrir o jogo Battleship")
    public UserStory4Page openBattleship() {
        dismissCookiesIfPresent();
        battleshipCard.shouldBe(visible).click();
        sleep(400);
        return this;
    }

    @Step("Iniciar partida contra o robô")
    public UserStory4Page startRobotMatch() {
        dismissCookiesIfPresent();
        playVsRobotButton.shouldBe(visible).click();

        try {
            usernameInput.shouldBe(visible, Duration.ofSeconds(4));
            usernameInput.clear();
            usernameInput.sendKeys("David129871");
            dismissCookiesIfPresent();
            if (submitNicknameButton.is(visible)) {
                submitNicknameButton.click();
            } else {
                usernameInput.pressEnter();
            }
            usernameInput.shouldNotBe(visible);
        } catch (AssertionError ignored) {
            // O campo de nickname não apareceu (sessão já tinha nickname)
        }

        dismissCookiesIfPresent();
        new WebDriverWait(getWebDriver(), Duration.ofSeconds(10))
                .until(driver -> driver.getCurrentUrl().contains("/en/r/"));
        return this;
    }

    @Step("Verificar se a sala contra o robô está aberta")
    public boolean isRobotMatchRoomOpen() {
        return url().contains("/en/r/");
    }
}