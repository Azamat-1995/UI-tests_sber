package pageObject;

import com.codeborne.selenide.SelenideElement;


import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class HomePage {

    /**
    * Кнопка "Сбербанк онлайн"
    */
    private static final SelenideElement loginButton = $x("//button[@class='header-widget-sbol-button__main']");

    /**
     * Метод ожидания и клик по кнопке Сбербанк онлайн
     */
    public static void loginButtonClick() {
        loginButton.shouldBe(visible).click();
    }
}
