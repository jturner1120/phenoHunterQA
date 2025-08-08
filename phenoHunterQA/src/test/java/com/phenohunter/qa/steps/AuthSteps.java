package com.phenohunter.qa.steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.assertj.core.api.Assertions;
import pages.DashboardPage;
import pages.LoginPage;
import io.github.cdimascio.dotenv.Dotenv;



import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.github.bonigarcia.wdm.WebDriverManager;

public class AuthSteps {
    private static final Dotenv dotenv = Dotenv.configure()
            .directory("src/test/resources")
            .ignoreIfMalformed()
            .ignoreIfMissing()
            .load();
    private WebDriver driver;
    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
    String baseUrl = dotenv.get("BASE_URL", System.getenv().getOrDefault("BASE_URL", "http://localhost:3000"));
    driver.get(baseUrl + "/login");
        loginPage = new LoginPage(driver);
    }

    @When("I enter valid credentials")
    public void i_enter_valid_credentials() {
    String username = dotenv.get("TEST_USER_EMAIL", System.getenv().getOrDefault("TEST_USER_EMAIL", "testuser"));
    String password = dotenv.get("TEST_USER_PASSWORD", System.getenv().getOrDefault("TEST_USER_PASSWORD", "password123"));
    loginPage.enterUsername(username);
    loginPage.enterPassword(password);
    }

    @When("I click the login button")
    public void i_click_the_login_button() {
        loginPage.clickLogin();
    }

    @Then("I should see the dashboard")
    public void i_should_see_the_dashboard() {
        dashboardPage = new DashboardPage(driver);
        Assertions.assertThat(dashboardPage.isAt()).isTrue();
    }

    @Given("I am on the signup page")
    public void i_am_on_the_signup_page() {
    String baseUrl = dotenv.get("BASE_URL", System.getenv().getOrDefault("BASE_URL", "http://localhost:3000"));
    driver.get(baseUrl + "/signup");
    }

    @When("I enter valid signup details")
    public void i_enter_valid_signup_details() {
        // Implement signup form fill (placeholder)
    }

    @When("I submit the signup form")
    public void i_submit_the_signup_form() {
        // Implement signup form submit (placeholder)
    }

    @Then("I should see a welcome message")
    public void i_should_see_a_welcome_message() {
        // Implement welcome message check (placeholder)
    }

    @Given("I am logged in")
    public void i_am_logged_in() {
        i_am_on_the_login_page();
        i_enter_valid_credentials();
        i_click_the_login_button();
    }

    @When("I navigate to the dashboard")
    public void i_navigate_to_the_dashboard() {
    String baseUrl = dotenv.get("BASE_URL", System.getenv().getOrDefault("BASE_URL", "http://localhost:3000"));
    driver.get(baseUrl + "/dashboard");
    }

    @Then("I should see my dashboard")
    public void i_should_see_my_dashboard() {
        dashboardPage = new DashboardPage(driver);
        Assertions.assertThat(dashboardPage.isAt()).isTrue();
    }
}
