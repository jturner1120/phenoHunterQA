package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import support.BasePage;

public class CommonComponents extends BasePage {
    private final By toast = By.cssSelector("[data-testid='toast']");
    private final By modal = By.cssSelector("[data-testid='modal']");
    private final By navBar = By.cssSelector("[data-testid='navbar']");

    public CommonComponents(WebDriver driver) {
        super(driver);
    }

    public boolean isToastVisible() {
        return driver.findElements(toast).size() > 0;
    }

    public boolean isModalVisible() {
        return driver.findElements(modal).size() > 0;
    }

    public boolean isNavBarVisible() {
        return driver.findElements(navBar).size() > 0;
    }
}
