package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.PropertyReader;

public class HomePage extends BasePage {

    private final By loginButtonLocator = By.xpath("//span[text()='Вход']");
    private final By avatarDropDownLocator = By.xpath
            ("//*[contains(@class,'lgt-avatar-circle')]/ancestor::*[contains(@class,'lgt-dropdown-trigger')]");
    private final By accountAndProfileLocator = By.xpath
            ("//*[@class='lgt-dropdown-menu-title-content']//*[text()='Аккаунт и профиль']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void openHomePage() {
        driver.get(PropertyReader.getProperty("pr-cy.baseUrl"));
    }

    public void openLoginModalPage() {
        driver.findElement(loginButtonLocator).click();
    }

    public boolean avatarDropDownIsVisible() {
        return driver.findElement(avatarDropDownLocator).isDisplayed();
    }

    public void avatarDropDownOpen() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(avatarDropDownLocator));
        driver.findElement(avatarDropDownLocator).click();
    }

    public void accountAndProfileOpen() {
        driver.findElement(accountAndProfileLocator).click();
    }
}
