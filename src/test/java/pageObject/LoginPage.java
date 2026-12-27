package pageObject;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.text;

import static com.codeborne.selenide.Selenide.$x;

public class LoginPage {

    /**
     * Кнопка принятия куки
     */
    private static final SelenideElement cookieButton = $x("//button[@type='button'][text()='Принять']");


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
    private static  final SelenideElement signInButton = $x("//button[@data-testid='button-continue']");

    /**
     * Локатор ошибки
     */
    private static final SelenideElement errorText = $x("//div[@id='password-error']");

    /**
     /* Принять куки
     */
    public static void acceptCookieButton() {
        if (cookieButton.exists()) {
            cookieButton.click();
            cookieButton.should(disappear);
        }
    }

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
        acceptCookieButton();
        signInButtonClick();
    }

    /**
     * Проверка вывода ошибки на экран и соотвествие эталонному значениб
     */

    public static void loginShouldShowError(String expectedText) {
        errorText.shouldHave(text(expectedText));
    }

}
