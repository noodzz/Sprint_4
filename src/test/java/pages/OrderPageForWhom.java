package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class OrderPageForWhom extends BasePage{
    //Локаторы формы "Для кого самокат"
    private By firstName = By.xpath(".//input[contains(@placeholder, 'Имя')]");
    private By lastName = By.xpath(".//input[contains(@placeholder,'Фамилия')]");
    private By address = By.xpath(".//input[contains(@placeholder,'Адрес')]");
    private By metroStation = By.xpath(".//input[contains(@placeholder,'метро')]");
    private By phoneNumber = By.xpath(".//input[contains(@placeholder,'Телефон')]");
    private By nextButton = By.xpath(".//button[text()='Далее']");

    //Дополнительное задание
    //Ошибка
    private By inputError = By.xpath(".//div[contains(@class, 'Input_Visible')]");
    private By metroError = By.xpath(".//div[contains(@class, 'Order_MetroError')]");

    public OrderPageForWhom(WebDriver driver) {
        super(driver);
    }

    public void setFirstName(String firstName) {
        driver.findElement(this.firstName).sendKeys(firstName);
    }

    public void setLastName(String lastName) {
        driver.findElement(this.lastName).sendKeys(lastName);
    }

    public void setAddress(String address) {
        driver.findElement(this.address).sendKeys(address);
    }

    public void setMetroStation(String metroStation) {
        if (metroStation == null || metroStation.isEmpty()) {
            return;
        }

        WebElement metroInput = driver.findElement(this.metroStation);
        metroInput.click();
        metroInput.sendKeys(metroStation);

        By stationOption = By.xpath(".//div[text()='" + metroStation + "']");

        wait.until(ExpectedConditions.visibilityOfElementLocated(stationOption));

        driver.findElement(stationOption).click();
    }

    public void setPhoneNumber(String phoneNumber) {
        driver.findElement(this.phoneNumber).sendKeys(phoneNumber);
    }

    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }

    public void fillForWhomForm(String firstName, String lastName, String address, String metroStation, String phoneNumber) {
        setFirstName(firstName);
        setLastName(lastName);
        setAddress(address);
        setMetroStation(metroStation);
        setPhoneNumber(phoneNumber);
        clickNextButton();
    }

    public void waitForLoadForm() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(phoneNumber));
    }

    public boolean isAnyErrorDisplayed() {
        List<WebElement> errors = driver.findElements(inputError);
        for (WebElement error : errors) {
            if (error.isDisplayed()) {
                return true;
            }
        }

        List<WebElement> metroErrors = driver.findElements(metroError);
        for (WebElement error : metroErrors) {
            if (error.isDisplayed()) {
                return true;
            }
        }

        return false;
    }
}
