package steps;

import io.qameta.allure.Step;
import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.SelectionAuthentication;



    public class AuthSteps {

        @Step("Принять куки если предложено")
        public void acceptCookieButtonOffer() {
            HomePage.acceptCookieButton();
        }

        @Step("Открыть главное меню и кликнуть кнопку Сбербанк онлайн»")
        public void sbolButtonClick() {
            HomePage.mainMenuButtonClick();
            HomePage.loginButtonClick();
        }

        @Step("Выбрать вариант авторизации по логину и паролю")
        public void optionWithCredential() {
            SelectionAuthentication.CredentialButtonClick();
        }

        @Step("Авторизация с логином {username}")
        public void loginAs(String username, String password) {
            LoginPage.login(username, password);
        }

        @Step("Проверка: отображается ошибка «{expectedText}»")
        public void shouldSeeLoginError(String expectedText) {
            LoginPage.loginShouldShowError(expectedText);
        }
    }


