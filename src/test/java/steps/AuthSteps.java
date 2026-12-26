package steps;

import io.qameta.allure.Step;
import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.SelectionAuthentication;



    public class AuthSteps {

        @Step("Нажимаем кнопку «Сбербанк Онлайн»")
        public void sbolButtonClick() {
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


