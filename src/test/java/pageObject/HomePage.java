package pageObject;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;


import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;

public class HomePage {


    /**
     * Кнопка "Главное меню"
     */
    private static final SelenideElement mainMenuButton = $x("//div[@class='header-widget__menu-button-right']/button[@class='header-widget-menu-button']");

    /**
    * Кнопка "Сбербанк онлайн"
    */
    private static final ElementsCollection loginButton = $$x("//div[text()='СберБанк Онлайн']//ancestor::button");


    /**
     * Метод ожидания и раскрытие меню по кнопке
     */
    public static void  mainMenuButtonClick() {
          mainMenuButton.shouldBe(visible).click();
      }

    /**
     * Метод ожидания и клик по кнопке Сбербанк онлайн
     */
    public static void loginButtonClick() {
        loginButton.filter(visible).first().shouldBe(visible).click();
    }
}
