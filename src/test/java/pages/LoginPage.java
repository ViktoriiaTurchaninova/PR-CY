package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import user.User;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    private final By loginWithPasswordLocator = By.cssSelector("div.auth-seg [ng-class*=loginForm]");
    private final By emailLocator = By.id("email");
    private final By passwordLocator = By.id("password");
    private final By loginButtonLocator = By.xpath("//button[text()='Войти']");

    public void checkValueAutSeg() {
        if (!driver.findElement(passwordLocator).isDisplayed()) {
            driver.findElement(loginWithPasswordLocator).click();
        }
    }

    public void loginWithPassword(User user) {
        driver.findElement(emailLocator).sendKeys(user.getEmail());
        driver.findElement(passwordLocator).sendKeys(user.getPassword());
        driver.findElement(loginButtonLocator).click();
    }
}
