package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.withFreePermission;
import static user.UserFactory.withStarterPermission;

public class LoginTest extends BaseTest {

    @DisplayName("Авторизация пользователя с бесплатным тарифом")
    @Test
    @Tag("Positive")
    public void loginFreeUser() {
        homePage.openHomePage();
        homePage.openLoginModalPage();
        loginModalPage.clickLoginWithPassword();
        loginPage.checkValueAutSeg();
        loginPage.loginWithPassword(withFreePermission());

        assertTrue(homePage.avatarDropDownIsVisible(),
                "DropDown меню для перехода в личный кабинет остутствует на странице");
    }

    @DisplayName("Авторизация пользователя с тарифом 'Начальный'")
    @Test
    @Tag("Positive")
    public void loginStarterUser() {
        homePage.openHomePage();
        homePage.openLoginModalPage();
        loginModalPage.clickLoginWithPassword();
        loginPage.checkValueAutSeg();
        loginPage.loginWithPassword(withStarterPermission());

        assertTrue(homePage.avatarDropDownIsVisible(),
                "DropDown меню для перехода в личный кабинет остутствует на странице");
    }
}
