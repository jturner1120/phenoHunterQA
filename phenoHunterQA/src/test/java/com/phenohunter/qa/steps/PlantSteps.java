Yes package com.phenohunter.qa.steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.assertj.core.api.Assertions.*;
import io.cucumber.java.PendingException;

public class PlantSteps {

    private static final io.github.cdimascio.dotenv.Dotenv dotenv = io.github.cdimascio.dotenv.Dotenv.configure()
            .directory("src/test/resources")
            .ignoreIfMalformed()
            .ignoreIfMissing()
            .load();
    private WebDriver driver;
    private pages.LoginPage loginPage;
    private pages.DashboardPage dashboardPage;
    private pages.PlantFormPage plantFormPage;
    private pages.PlantDetailPage plantDetailPage;
    private String createdPlantUid;

    @io.cucumber.java.Before
    public void setUp() {
        io.github.bonigarcia.wdm.WebDriverManager.chromedriver().setup();
        driver = new org.openqa.selenium.chrome.ChromeDriver();
        driver.manage().window().maximize();
    }

    @io.cucumber.java.After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }


    @Given("I am logged in as a test user")
    public void i_am_logged_in_as_a_test_user() {
        String baseUrl = dotenv.get("BASE_URL", System.getenv().getOrDefault("BASE_URL", "http://localhost:3000"));
        driver.get(baseUrl + "/login");
        loginPage = new pages.LoginPage(driver);
        String username = dotenv.get("TEST_USER_EMAIL", System.getenv().getOrDefault("TEST_USER_EMAIL", "testuser"));
        String password = dotenv.get("TEST_USER_PASSWORD", System.getenv().getOrDefault("TEST_USER_PASSWORD", "password123"));
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
        dashboardPage = new pages.DashboardPage(driver);
        org.assertj.core.api.Assertions.assertThat(dashboardPage.isAt()).isTrue();
    }


    @When("I create a new plant with a unique name")
    public void i_create_a_new_plant_with_a_unique_name() {
        String baseUrl = dotenv.get("BASE_URL", System.getenv().getOrDefault("BASE_URL", "http://localhost:3000"));
        // Navigate to plant creation page (assume /plants/new)
        driver.get(baseUrl + "/plants/new");
        plantFormPage = new pages.PlantFormPage(driver);
        String uniquePlantName = "AutoPlant-" + System.currentTimeMillis();
        plantFormPage.enterPlantName(uniquePlantName);
        plantFormPage.clickSave();
        // Assume redirect to detail page after save
        plantDetailPage = new pages.PlantDetailPage(driver);
    }


    @Then("the plant UID is visible on the detail page")
    public void the_plant_uid_is_visible_on_the_detail_page() {
        String plantUid = plantDetailPage.getPlantUid();
        org.assertj.core.api.Assertions.assertThat(plantUid).isNotBlank();
        this.createdPlantUid = plantUid;
    }


    @When("I click the copy-to-clipboard button for the plant UID")
    public void i_click_the_copy_to_clipboard_button_for_the_plant_uid() {
        // Assume there is a button with data-testid='copy-uid'
        By copyButton = By.cssSelector("[data-testid='copy-uid']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(copyButton));
        btn.click();
    }


    @Then("a toast appears confirming the UID was copied")
    public void a_toast_appears_confirming_the_uid_was_copied() {
        pages.CommonComponents common = new pages.CommonComponents(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean toastVisible = wait.until(d -> common.isToastVisible());
        org.assertj.core.api.Assertions.assertThat(toastVisible).isTrue();
    }


    @When("I clone the plant from its parent")
    public void i_clone_the_plant_from_its_parent() {
        // Assume a clone button exists on the detail page
        By cloneButton = By.cssSelector("[data-testid='clone-plant']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(cloneButton));
        btn.click();
        // After cloning, assume redirect to new plant detail page
        plantDetailPage = new pages.PlantDetailPage(driver);
    }


    @Then("the new plant UID increments the cXX suffix")
    public void the_new_plant_uid_increments_the_cxx_suffix() {
        String newUid = plantDetailPage.getPlantUid();
        org.assertj.core.api.Assertions.assertThat(newUid).isNotBlank();
        // Optionally, check that the UID ends with cXX (e.g., c01, c02)
        org.assertj.core.api.Assertions.assertThat(newUid).matches(".*c\\d{2}$");
    }


    @When("I harvest the plant")
    public void i_harvest_the_plant() {
        // Assume a harvest button exists on the detail page
        By harvestButton = By.cssSelector("[data-testid='harvest-plant']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(harvestButton));
        btn.click();
    }


    @Then("the plant status is updated to 'Harvested'")
    public void the_plant_status_is_updated_to_harvested() {
        // Assume status is shown on detail page with data-testid='plant-status'
        By statusLabel = By.cssSelector("[data-testid='plant-status']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String status = wait.until(ExpectedConditions.visibilityOfElementLocated(statusLabel)).getText();
        org.assertj.core.api.Assertions.assertThat(status).isEqualToIgnoringCase("Harvested");
    }


    @Given("a plant exists in the Strain Registry")
    public void a_plant_exists_in_the_strain_registry() {
        // Navigate to strain registry and ensure at least one plant exists
        String baseUrl = dotenv.get("BASE_URL", System.getenv().getOrDefault("BASE_URL", "http://localhost:3000"));
        driver.get(baseUrl + "/strains");
        // Optionally, check for at least one strain row
        By strainRow = By.cssSelector("[data-testid='strain-row']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        int strainCount = driver.findElements(strainRow).size();
        org.assertj.core.api.Assertions.assertThat(strainCount).isGreaterThan(0);
    }


    @When("I reuse the strain for a new plant")
    public void i_reuse_the_strain_for_a_new_plant() {
        // Assume a reuse button exists for the first strain
        By reuseButton = By.cssSelector("[data-testid='reuse-strain']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(reuseButton));
        btn.click();
        // Assume redirect to new plant form
        plantFormPage = new pages.PlantFormPage(driver);
        String uniquePlantName = "AutoPlant-" + System.currentTimeMillis();
        plantFormPage.enterPlantName(uniquePlantName);
        plantFormPage.clickSave();
        plantDetailPage = new pages.PlantDetailPage(driver);
    }


    @Then("the new plant is linked to the registry strain")
    public void the_new_plant_is_linked_to_the_registry_strain() {
        // Assume linkage is shown on detail page with data-testid='linked-strain'
        By linkedStrain = By.cssSelector("[data-testid='linked-strain']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String strain = wait.until(ExpectedConditions.visibilityOfElementLocated(linkedStrain)).getText();
        org.assertj.core.api.Assertions.assertThat(strain).isNotBlank();
    }
}
