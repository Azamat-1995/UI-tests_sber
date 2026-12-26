package pageObject;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Selenide.$x;

public class HomePage {

    /*
    * Кнопка залогиниться
    */
    private final SelenideElement loginButton = $x("//button[@class='header-widget-sbol-button__main']");

    /**
     * Ожидание и клик по кнопке Сбербанк онлайн
     */
    public void loginButtonClick() {
        loginButton.shouldBe(clickable).click();
    }
}
