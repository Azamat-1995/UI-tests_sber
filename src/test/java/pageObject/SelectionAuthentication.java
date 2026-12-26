package pageObject;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Selenide.$x;

public class SelectionAuthentication {

    /*
     * Кнопка "по логину и паролю"
     */
    private final SelenideElement credentialButton = $x("//button[@aria-label='По логину и паролю']");

    /*
     * Кнопка "по логину и паролю"
     */
    public void CredentialButtonclick() {
        credentialButton.shouldBe(clickable).click();
    }
}
