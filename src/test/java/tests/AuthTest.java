package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import steps.AuthSteps;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

@DisplayName("Ошибка при аутентификации с несуществующим логином и паролем")
class AuthTest {

    private final AuthSteps authSteps = new AuthSteps();

    private static final String INVALID_LOGIN = "test@test.ru";
    private static final String INVALID_PASSWORD = "wrongtest123";
    private static final String EXPECTED_ERROR = "Неверный логин или пароль.";


    @BeforeEach
    void setUp() {
        open("https://www.sberbank.ru/");
        sleep(5000);
    }

    @Test
    @DisplayName("При неверных кредах выводится ошибка")
    void shouldShowErrorForInvalidCredentials() {
        authSteps.sbolButtonClick();
        authSteps.optionWithCredential();
        authSteps.loginAs(INVALID_LOGIN, INVALID_PASSWORD);
        authSteps.shouldSeeLoginError(EXPECTED_ERROR);
    }
}
