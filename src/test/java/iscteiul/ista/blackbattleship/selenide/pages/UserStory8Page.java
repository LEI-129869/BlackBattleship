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
 * Page Object (Selenide + Page Factory) for US8.
 * Encapsulates opening Battleship, starting a match with a friend,
 * and verifying the generated match room URL.
 */
public class UserStory8Page {
    private static final String URL = "https://papergames.io/en/";

    @FindBy(css = "button.fc-cta-do-not-consent")
    private SelenideElement doNotConsentButton;

    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private SelenideElement battleshipCard;

    @FindBy(xpath = "//button[@type='button' and .//span[normalize-space()='Play with a friend']]")
    private SelenideElement playWithFriendButton;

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
    public UserStory8Page openHomePage() {
        open(URL);
        dismissCookiesIfPresent();
        battleshipCard.shouldBe(visible);
        return this;
    }

    @Step("Abrir o jogo Battleship")
    public UserStory8Page openBattleship() {
        dismissCookiesIfPresent();
        battleshipCard.shouldBe(visible).click();
        sleep(400);
        return this;
    }

    @Step("Criar partida com amigo")
    public UserStory8Page createFriendMatch() {
        dismissCookiesIfPresent();
        playWithFriendButton.shouldBe(visible).click();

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

    @Step("Verificar se a sala de convite com amigo foi criada")
    public boolean isFriendRoomCreated() {
        return url().contains("/en/r/");
    }
}