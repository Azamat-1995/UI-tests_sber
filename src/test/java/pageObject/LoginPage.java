package pageObject;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class LoginPage {

    /**
    * Поле ввода логина
    */
    private static final SelenideElement emailField = $x("//input[@aria-describedby='login-description']");

    /**
     * Поле ввода пароля
     */
    private static final SelenideElement passwordField = $x("//input[@aria-describedby='password-description']");

    /**
     * Кнопка Войти
     */
    private static  final SelenideElement signInButton = $x("//button[@class='ruIQmtG1nN9y75pI2I5Y fTJGKJhXbRGKZNx_OWYW CxCOHh5ZhUiIq7uFN7LE']");

    /**
     * Локатор ошибки
     */
    private static final SelenideElement errorText = $x("//p[text()='Неверный логин или пароль. Если не можете войти, ']");

    /**
     * Заполняет поле emailField
     */
    public static void setEmailField(String username) {
        emailField.setValue(username);
    }

    /**
     * Заполняет поле passwordField
     */
    public static void setPasswordField(String password) {
        passwordField.setValue(password);
    }

    /**
     * Клик по кнопке Войти
     */
    public static void signInButtonClick() {
        signInButton.click();
    }

    /**
     * Общий шаг идентификации
     */
    public static void login(String username, String password) {
        setEmailField(username);
        setPasswordField(password);
        signInButtonClick();
    }

    /**
     * Проверка вывода ошибки на экран и соотвествие эталонному значениб
     */

    public static void loginShouldShowError(String expectedText) {
        errorText.shouldBe(visible).shouldHave(text(expectedText));
    }

}
