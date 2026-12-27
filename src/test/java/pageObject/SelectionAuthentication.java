package pageObject;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Selenide.$x;

public class SelectionAuthentication {

    /**
     * Кнопка "по логину и паролю"
     */
    private static final SelenideElement credentialButton = $x("//button[@aria-label='По логину и паролю']");

    /**
     * Клик по кнопке "по логину и паролю"
     */
    public static void  CredentialButtonClick() {
        credentialButton.shouldBe(clickable).click();
    }
}
