package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import support.BasePage;

public class PlantFormPage extends BasePage {
    private final By plantNameInput = By.cssSelector("[data-testid='plant-name']");
    private final By saveButton = By.cssSelector("[data-testid='plant-save']");

    public PlantFormPage(WebDriver driver) {
        super(driver);
    }

    public void enterPlantName(String name) {
        driver.findElement(plantNameInput).sendKeys(name);
    }

    public void clickSave() {
        driver.findElement(saveButton).click();
    }
}
