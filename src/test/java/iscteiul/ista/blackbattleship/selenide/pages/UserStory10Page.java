package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Page Object (Selenide + Page Factory) for US10.
 * Encapsulates opening Battleship, opening the tournament creation flow,
 * and confirming the tournament modal/form is displayed.
 */
public class UserStory10Page {
    private static final String URL = "https://papergames.io/en/";

    @FindBy(css = "button.fc-cta-do-not-consent")
    private SelenideElement doNotConsentButton;

    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private SelenideElement battleshipCard;

    @FindBy(xpath = "//*[self::button or self::a][contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'create tournament') or contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'create a tournament')]")
    private SelenideElement createTournamentButton;

    @FindBy(css = "input[formcontrolname='username']")
    private SelenideElement usernameInput;

    @FindBy(css = "app-guest-username button[type='submit'], form button[type='submit'], button[type='submit']")
    private SelenideElement submitNicknameButton;

    @FindBy(css = "mat-dialog-container, .modal, form")
    private SelenideElement tournamentDialog;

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
    public UserStory10Page openHomePage() {
        open(URL);
        dismissCookiesIfPresent();
        battleshipCard.shouldBe(visible);
        return this;
    }

    @Step("Abrir o jogo Battleship")
    public UserStory10Page openBattleship() {
        dismissCookiesIfPresent();
        battleshipCard.shouldBe(visible).click();
        sleep(400);
        return this;
    }

    @Step("Clicar em 'Create tournament' e submeter nickname se pedido")
    public UserStory10Page openCreateTournament() {
        dismissCookiesIfPresent();
        createTournamentButton.shouldBe(visible).click();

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
            sleep(400);
        } catch (AssertionError ignored) {
            // O campo de nickname não apareceu (sessão já tinha nickname)
        }

        dismissCookiesIfPresent();
        return this;
    }

    @Step("Verificar se o diálogo ou formulário de torneio está visível")
    public boolean isTournamentFlowVisible() {
        return tournamentDialog.exists() || !url().equals(URL);
    }
}