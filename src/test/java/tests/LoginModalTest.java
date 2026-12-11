package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static enums.ButtonNaming.LOGIN_WITH_PASSWORD;
import static enums.Colors.OFF_BLACK;
import static enums.Colors.SOFT_GREY_WHITE;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginModalTest extends BaseTest {

    @BeforeEach
    public void open() {
        homePage.openHomePage();
        homePage.openLoginModalPage();
    }

    @DisplayName("Проверка визуального отображения кнопки 'Вход по паролю'")
    @Test
    @Tag("Positiveve")
    public void checkLoginWithPasswordButton() {
        assertTrue(loginModalPage.loginWithPasswordButtonIsVisible(),
                "Кнопка 'Вход по паролю' отсутствует на странице");
        assertEquals(SOFT_GREY_WHITE.getRgba(), loginModalPage.getColorBackgroundLoginWithPasswordButton(),
                "Неверный цвет заливки кнопки 'Вход по паролю'");
        assertEquals(OFF_BLACK.getRgba(), loginModalPage.getColorTextLoginWithPasswordButton(),
                "Неверный цвет текста кнопки 'Вход по паролю'");
        assertEquals(LOGIN_WITH_PASSWORD.getDisplayName(), loginModalPage.getTextLoginWithPasswordButton(), "Неверный текст кнопки 'Вход по паролю'");
    }
}
