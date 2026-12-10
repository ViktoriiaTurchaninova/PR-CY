package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginModalPage extends BasePage {
    public LoginModalPage(WebDriver driver) {
        super(driver);
    }

    private final By loginModalLocator = By.className("lgt-modal-body");
    private final By loginWithPasswordLocator = By.cssSelector("a[href*='oauthGetLoginUrl']");

    public void clickLoginWithPassword() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginModalLocator));
        driver.findElement(loginWithPasswordLocator).click();
    }

    public boolean loginWithPasswordButtonIsVisible() {
        return driver.findElement(loginWithPasswordLocator).isDisplayed();
    }

    public String getTextLoginWithPasswordButton() {
        return driver.findElement(loginWithPasswordLocator).getText();
    }

    public String getColorTextLoginWithPasswordButton() {
        return driver.findElement(loginWithPasswordLocator).getCssValue("text-decoration-color");
    }

    public String getColorBackgroundLoginWithPasswordButton() {
        return driver.findElement(loginWithPasswordLocator).getCssValue("background-color");
    }
}
