package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrderConfirmedModal {
    private WebDriver driver;
    private By title = By.className("Order_ModalHeader__3FDaJ");

    public OrderConfirmedModal(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isSuccessMessageDisplayed () {
        return driver.findElement(title).getText().contains("Заказ оформлен");
    }

    public void waitForModalLoad() {
        new WebDriverWait(driver, 3).until(ExpectedConditions.visibilityOfElementLocated(title));
    }
}
