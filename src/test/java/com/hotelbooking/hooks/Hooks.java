package com.hotelbooking.hooks;

import com.hotelbooking.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/**
 * Starts Chrome only for @ui scenarios so @api tests run blazing fast
 * without spinning up a browser.
 */
public class Hooks {

    @Before("@ui")
    public void setUpUi() {
        DriverManager.initDriver();
    }

    @After("@ui")
    public void tearDownUi(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failure Screenshot");
        }
        DriverManager.quitDriver();
    }
}
