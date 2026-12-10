package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.*;

import java.time.Duration;

public class BaseTest {

    WebDriver driver;
    HomePage homePage;
    LoginModalPage loginModalPage;
    LoginPage loginPage;
    UserProfilePage userProfilePage;
    PdfReportsBrandingPage pdfReportsBrandingPage;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("headless");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
        homePage = new HomePage(driver);
        loginModalPage = new LoginModalPage(driver);
        loginPage = new LoginPage(driver);
        userProfilePage = new UserProfilePage(driver);
        pdfReportsBrandingPage = new PdfReportsBrandingPage(driver);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
