package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class TrackPage extends BasePage {
    private By notFound = By.xpath(".//img[@alt='Not found']");

    public TrackPage(WebDriver driver) {
        super(driver);
    }

    public void waitForLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(notFound));
    }

    public boolean isErrorDisplayed() {
        return driver.findElement(notFound).isDisplayed();
    }
}
