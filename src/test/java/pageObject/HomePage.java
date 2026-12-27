package pageObject;

import com.codeborne.selenide.SelenideElement;


import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class HomePage {

    /**
     * Кнопка "Главное меню"
     */
    private static final SelenideElement mainMenuButton = $x("//div[@class='header-widget__menu-button-right']/button[@class='header-widget-menu-button']");

    /**
    * Кнопка "Сбербанк онлайн"
    */
    private static final SelenideElement loginButton = $x("//button[@class='header-widget-sbol-button__main header-widget-sbol-button__main_isOpenMenu']");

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
        loginButton.shouldBe(visible).click();
    }
}
