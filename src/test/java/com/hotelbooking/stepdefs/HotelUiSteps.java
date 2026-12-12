package com.hotelbooking.stepdefs;

import com.hotelbooking.config.ConfigManager;
import com.hotelbooking.pages.AdminPage;
import com.hotelbooking.pages.HomePage;
import com.hotelbooking.utils.DriverManager;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.Map;

public class HotelUiSteps {
    private HomePage homePage;
    private AdminPage adminPage;

    @Given("I open the Hotel Booking home page")
    public void openHomePage() {
        homePage = new HomePage(DriverManager.getDriver()).open();
    }

    @Then("the page title should contain {string}")
    public void verifyPageTitle(String expected) {
        Assert.assertTrue(homePage.getPageTitle().contains(expected),
                "Expected title to contain '" + expected + "' but was '" + homePage.getPageTitle() + "'");
    }

    @And("at least {int} room card should be displayed")
    public void verifyRoomCardsCount(int minCount) {
        int actual = homePage.getDisplayedRoomsCount();
        Assert.assertTrue(actual >= minCount,
                "Expected at least " + minCount + " room card(s), found " + actual);
    }

    @When("I fill the contact form with:")
    public void fillContactForm(DataTable dataTable) {
        Map<String, String> data = dataTable.asMap(String.class, String.class);
        homePage.fillContactForm(
                data.get("name"),
                data.get("email"),
                data.get("phone"),
                data.get("subject"),
                data.get("message")
        );
    }

    @When("I submit the contact form")
    public void submitContactForm() {
        homePage.submitContactForm();
    }

    @Then("a contact confirmation message should be displayed for {string}")
    public void verifyContactSuccess(String expectedName) {
        String message = homePage.getSuccessMessage();
        Assert.assertTrue(message.contains(expectedName),
                "Expected confirmation message for '" + expectedName + "', got: " + message);
    }

    @Then("a contact validation error message should be displayed")
    public void verifyContactError() {
        String error = homePage.getErrorMessage();
        Assert.assertFalse(error.isBlank(), "Expected validation error message to be displayed");
    }

    @Given("I open the Hotel Admin login page")
    public void openAdminLoginPage() {
        adminPage = new AdminPage(DriverManager.getDriver()).open();
    }

    @When("I log in as admin with valid credentials")
    public void loginAsValidAdmin() {
        adminPage.login(
                ConfigManager.get("uiAdminUsername"),
                ConfigManager.get("uiAdminPassword")
        );
    }

    @When("I log in with username {string} and password {string}")
    public void loginWithCredentials(String username, String password) {
        adminPage.login(username, password);
    }

    @Then("the admin dashboard should be visible")
    public void verifyAdminDashboardVisible() {
        Assert.assertTrue(adminPage.isAdminDashboardVisible(), "Expected admin dashboard to be visible");
    }

    @When("I log out from the admin dashboard")
    public void logoutFromAdminDashboard() {
        adminPage.logout();
    }

    @Then("the admin dashboard should not be visible")
    public void verifyAdminDashboardNotVisible() {
        Assert.assertFalse(adminPage.isAdminDashboardVisible(), "Expected admin dashboard to be hidden after logout");
    }

    @Then("an admin login error message should be displayed")
    public void verifyAdminLoginError() {
        String error = adminPage.getLoginErrorMessage();
        Assert.assertFalse(error.isBlank(), "Expected login error message to be displayed");
    }
}
