package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class PdfReportsBrandingPage extends BasePage {

    private final By titleLocator = By.xpath("//div[text()='Отчёты PDF и брендирование']");
    private final By tabNavigationLocator = By.cssSelector(".lgt-tabs-nav-list [role='tab']");
    private final By alertWarningLocator = By.className("lgt-alert-warning");
    private static final String INPUT_FIELD_PATTERN = ".lgt-tabs-content.lgt-tabs-content-active %s";
    private final By sloganInputFieldLocator = By.cssSelector(INPUT_FIELD_PATTERN.formatted("input.lgt-input"));
    private final By logoInputFieldLocator = By.cssSelector(INPUT_FIELD_PATTERN.formatted("input[name='logo']"));
    private final By introInputFieldLocator = By.cssSelector(INPUT_FIELD_PATTERN.formatted("textarea.lgt-input:first-child"));
    private final By conclusionInputFieldLocator = By.cssSelector(INPUT_FIELD_PATTERN.formatted("textarea.lgt-input:first-child"));

    public PdfReportsBrandingPage(WebDriver driver) {
        super(driver);
    }

    public boolean sloganInputFieldIsEnabled() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(sloganInputFieldLocator));
        return driver.findElement(sloganInputFieldLocator).isEnabled();
    }

    public boolean logoInputFieldIsEnabled() {
        return driver.findElement(logoInputFieldLocator).isEnabled();
    }

    public boolean introInputFieldIsEnabled() {
        return driver.findElement(introInputFieldLocator).isEnabled();
    }

    public boolean conclusionInputFieldIsEnabled() {
        return driver.findElement(conclusionInputFieldLocator).isEnabled();
    }

    public String getTextTitle() {
        return driver.findElement(titleLocator).getText();
    }

    public String getColorTextTitle() {
        return driver.findElement(titleLocator).getCssValue("color");
    }

    public ArrayList<String> getTabNames() {
        List<WebElement> allNames = driver.findElements(tabNavigationLocator);
        ArrayList<String> names = new ArrayList<>();
        for (WebElement tab : allNames) {
            String tabNames = tab.getText();
            names.add(tabNames);
        }
        return names;
    }

    public boolean alertWarningIsVisible() {
        return driver.findElement(alertWarningLocator).isDisplayed();
    }

    public String getTextAlertWarning() {
        return driver.findElement(alertWarningLocator).getText();
    }

    public String getColorTextAlertWarning() {
        return driver.findElement(alertWarningLocator).getCssValue("color");
    }

    public String getColorBackgroundColor() {
        return driver.findElement(alertWarningLocator).getCssValue("background-color");
    }

    public String getColorBorderAlertWarning() {
        return driver.findElement(alertWarningLocator).getCssValue("border-top-color");
    }
}
