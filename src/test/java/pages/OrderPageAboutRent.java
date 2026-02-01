package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class OrderPageAboutRent {
    private WebDriver driver;

    //Локаторы формы "Про аренду"
    private By scooterOrderDate = By.xpath(".//input[contains(@placeholder,'Когда')]");
    private By rentalPeriod = By.className("Dropdown-root");
    private By orderButton = By.xpath(".//div[@class='Order_Buttons__1xGrp']/button[text()='Заказать']");

    public OrderPageAboutRent(WebDriver driver) {
        this.driver = driver;
    }

    public void setDate(String date) {
        if (date == null || date.isEmpty()) {
            return;
        }
        WebElement dateElement = driver.findElement(scooterOrderDate);
        dateElement.sendKeys(date);
        dateElement.sendKeys(Keys.RETURN);

    }

    public void setRentalPeriod(String period) {
        if (period == null || period.isEmpty()) {
            return;
        }
        driver.findElement(rentalPeriod).click();
        driver.findElement(By.xpath(".//div[@class='Dropdown-option' and text()='" + period + "']")).click();
    }

    public void clickOrder() {
        driver.findElement(orderButton).click();
    }

    public void fillAboutRentForm(String date, String period) {
        setDate(date);
        setRentalPeriod(period);
        clickOrder();
    }

    public void waitForLoadForm() {
        new WebDriverWait(driver, 3).until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//div[text()='Про аренду']")));
    }

}

