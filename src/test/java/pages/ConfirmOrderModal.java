package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class ConfirmOrderModal {
    private WebDriver driver;
    private By yesButton = By.xpath(".//button[text()='Да']");

    public ConfirmOrderModal(WebDriver driver) {
        this.driver = driver;
    }

    public void confirmOrder() {
        driver.findElement(yesButton).click();
    }

    public void waitForConfirmModal() {
        new WebDriverWait(driver, 3).until(ExpectedConditions.visibilityOfElementLocated(yesButton));
    }

    public boolean isModalDisplayed() {
        List<WebElement> elements = driver.findElements(By.xpath(".//button[text()='Да']"));
        return !elements.isEmpty() && elements.get(0).isDisplayed();
    }

}
