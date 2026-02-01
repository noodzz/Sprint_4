package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    private By cookieButton = By.className("App_CookieButton__3cvqF");
    private By trackButton = By.xpath(".//button[text()='Статус заказа']");
    private By inputTrackNumber = By.xpath(".//input[@placeholder='Введите номер заказа']");
    private By goButton = By.xpath(".//button[text()='Go!']");

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 10);
    }

    public void acceptCookie() {
        wait.until(ExpectedConditions.elementToBeClickable(cookieButton));
        driver.findElement(cookieButton).click();
    }

    public void trackOrder(String trackNumber) {
        driver.findElement(trackButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(inputTrackNumber));
        driver.findElement(inputTrackNumber).sendKeys(trackNumber);
        driver.findElement(goButton).click();
    }


}
