package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import support.BasePage;

public class PlantListPage extends BasePage {
    private final By plantRows = By.cssSelector("[data-testid='plant-row']");

    public PlantListPage(WebDriver driver) {
        super(driver);
    }

    public int getPlantCount() {
        return driver.findElements(plantRows).size();
    }
}
