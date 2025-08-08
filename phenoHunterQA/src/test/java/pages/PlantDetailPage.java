package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import support.BasePage;

public class PlantDetailPage extends BasePage {
    private final By plantUid = By.cssSelector("[data-testid='plant-uid']");

    public PlantDetailPage(WebDriver driver) {
        super(driver);
    }

    public String getPlantUid() {
        return driver.findElement(plantUid).getText();
    }
}
