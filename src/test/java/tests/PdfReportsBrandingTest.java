package tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import user.User;
import user.UserFactory;

import java.util.stream.Stream;

import static enums.Colors.*;
import static enums.TitleNaming.PDF_REPORTS_BRANDING;
import static org.junit.jupiter.api.Assertions.*;
import static utils.TestData.expectedTabNames;
import static utils.TestData.textAlertWarning;

public class PdfReportsBrandingTest extends BaseTest {

    @ParameterizedTest(name = "Проверка отображения страницы при авторизации с аккаунтом: User {0} ")
    @MethodSource("usersData")
    public void verifyPageDisplayDependingOnUserAccount(User user) {
        homePage.openHomePage();
        homePage.openLoginModalPage();
        loginModalPage.clickLoginWithPassword();
        loginPage.checkValueAutSeg();
        loginPage.loginWithPassword(user);
        homePage.avatarDropDownOpen();
        homePage.accountAndProfileOpen();
        userProfilePage.openPdfReportsBrandingPage();

        assertFalse(pdfReportsBrandingPage.sloganInputFieldIsEnabled());
        assertFalse(pdfReportsBrandingPage.logoInputFieldIsEnabled());
        assertFalse(pdfReportsBrandingPage.introInputFieldIsEnabled());
        assertFalse(pdfReportsBrandingPage.conclusionInputFieldIsEnabled());
        assertTrue(pdfReportsBrandingPage.getTabNames().equals(expectedTabNames));
        assertEquals(OFF_BLACK.getRgba(), pdfReportsBrandingPage.getColorTextTitle(),
                "Неверный цвет текста заголовка");
        assertEquals(PDF_REPORTS_BRANDING.getDisplayName(), pdfReportsBrandingPage.getTextTitle(),
                "Неверный текст заголовка");
        assertTrue(pdfReportsBrandingPage.alertWarningIsVisible(), "Плашка-предупреждение отсутсвует");
        assertEquals(textAlertWarning, pdfReportsBrandingPage.getTextAlertWarning(),
                "Неверный текст плашки-предупреждения");
        assertEquals(OFF_BLACK.getRgba(), pdfReportsBrandingPage.getColorTextAlertWarning(),
                "Неверный цвет текста плашки-предупреждения");
        assertEquals(LEMON_CHIFFON.getRgba(), pdfReportsBrandingPage.getColorBorderAlertWarning(),
                "Неверный цвет границ плашки-предупреждения");
        assertEquals(IVORY.getRgba(), pdfReportsBrandingPage.getColorBackgroundColor(),
                "Неверный цвет заливки плашки-предупреждения");
    }

    static Stream<Arguments> usersData() {
        User freeUser = UserFactory.withFreePermission();
        User starterUser = UserFactory.withStarterPermission();

        return Stream.of(
                Arguments.of(
                        freeUser
                ),
                Arguments.of(
                        starterUser
                )
        );
    }
}
