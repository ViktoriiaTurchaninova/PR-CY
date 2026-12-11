package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UserProfilePage extends BasePage {

    private static final String HREF_PATTERN = "a[href*='%s']";
    private final By pdfReportsBrandingLocator = By.cssSelector(HREF_CONTAINS_PATTERN.formatted("settings/reports/"));

    public UserProfilePage(WebDriver driver) {
        super(driver);
    }

    public void openPdfReportsBrandingPage() {
        driver.findElement(pdfReportsBrandingLocator).click();
    }
}
