package com.hotelbooking.pages;

import com.hotelbooking.config.ConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the Shady Meadows B&B public home page (automationintesting.online).
 */
public class HomePage extends BasePage {
    private static final By ROOMS_SECTION = By.id("rooms");
    private static final By ROOM_CARDS = By.cssSelector("#rooms a[href*='/reservation/'], #rooms .room-card, #rooms .card");
    private static final By NAME_INPUT = By.cssSelector("[data-testid='ContactName'], #name");
    private static final By EMAIL_INPUT = By.cssSelector("[data-testid='ContactEmail'], #email");
    private static final By PHONE_INPUT = By.cssSelector("[data-testid='ContactPhone'], #phone");
    private static final By SUBJECT_INPUT = By.cssSelector("[data-testid='ContactSubject'], #subject");
    private static final By MESSAGE_INPUT = By.cssSelector("[data-testid='ContactDescription'], #description");
    private static final By SUBMIT_BUTTON = By.cssSelector("#contact button.btn-primary, #submitContact, #contact button[type='submit']");
    private static final By ERROR_ALERT = By.cssSelector("#contact .alert-danger");
    private static final By SUCCESS_HEADING = By.cssSelector("#contact h3");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get(ConfigManager.getUiBaseUrl());
        waitForVisible(ROOMS_SECTION);
        return this;
    }

    public int getDisplayedRoomsCount() {
        waitForVisible(ROOMS_SECTION);
        wait.until(d -> !d.findElements(ROOM_CARDS).isEmpty());
        return driver.findElements(ROOM_CARDS).size();
    }

    public void fillContactForm(String name, String email, String phone, String subject, String message) {
        type(NAME_INPUT, name);
        type(EMAIL_INPUT, email);
        type(PHONE_INPUT, phone);
        type(SUBJECT_INPUT, subject);
        type(MESSAGE_INPUT, message);
    }

    public void submitContactForm() {
        jsClick(SUBMIT_BUTTON);
    }

    public String getErrorMessage() {
        return getText(ERROR_ALERT);
    }

    public String getSuccessMessage() {
        return wait.until(d -> {
            String text = d.findElement(SUCCESS_HEADING).getText().trim();
            return text.contains("Thanks for getting in touch") ? text : null;
        });
    }
}
