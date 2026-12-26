package pageObject;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class LoginPage {

    /*
    * Поле ввода логина
    */
    private final SelenideElement emailField = $x("//input[@aria-describedby='login-description']");
}
