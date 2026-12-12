package com.hotelbooking.pages;

import com.hotelbooking.config.ConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the Restful-Booker Platform Admin portal (/admin).
 */
public class AdminPage extends BasePage {
    private static final By USERNAME_INPUT = By.cssSelector("#username, [data-testid='username']");
    private static final By PASSWORD_INPUT = By.cssSelector("#password, [data-testid='password']");
    private static final By LOGIN_BUTTON = By.cssSelector("#doLogin, [data-testid='doLogin'], button[type='submit']");
    private static final By LOGOUT_BUTTON = By.xpath("//button[normalize-space()='Logout'] | //a[normalize-space()='Logout']");
    private static final By LOGIN_ERROR = By.cssSelector(".alert-danger, [role='alert']");

    public AdminPage(WebDriver driver) {
        super(driver);
    }

    public AdminPage open() {
        driver.get(ConfigManager.getUiBaseUrl() + "/admin");
        waitForVisible(USERNAME_INPUT);
        return this;
    }

    public void login(String username, String password) {
        type(USERNAME_INPUT, username);
        type(PASSWORD_INPUT, password);
        click(LOGIN_BUTTON);
    }

    public boolean isAdminDashboardVisible() {
        try {
            return waitForVisible(LOGOUT_BUTTON).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getLoginErrorMessage() {
        return getText(LOGIN_ERROR);
    }

    public void logout() {
        click(LOGOUT_BUTTON);
        wait.until(d -> d.findElements(LOGOUT_BUTTON).isEmpty());
    }
}
