package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.ConfirmOrderModal;
import pages.OrderPageAboutRent;
import pages.OrderPageForWhom;

@RunWith(Parameterized.class)
public class AboutRentValidationTest {
    private WebDriver driver;

    private final String date;
    private final String rentalPeriod;

    public AboutRentValidationTest(String date, String rentalPeriod) {
        this.date = date;
        this.rentalPeriod = rentalPeriod;
    }

    @Parameterized.Parameters
    public static Object[][] data() {
        return new Object[][]{
                {"", "двое суток"},
                {"01.02.2026", ""},
        };
    }

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.get("https://qa-scooter.praktikum-services.ru/order");
    }

    private void fillValidForWhomForm() {
        OrderPageForWhom objOrderPageForWhom = new OrderPageForWhom(driver);
        objOrderPageForWhom.waitForLoadForm();
        objOrderPageForWhom.acceptCookie();
        objOrderPageForWhom.fillForWhomForm("Анастасия", "Иванова", "Пушкина 48", "Комсомольская", "+79389987738");
    }

    @Test
    public void shouldValidateAboutRentForm() {
        fillValidForWhomForm(); // первая форма всегда валидная

        OrderPageAboutRent rentForm = new OrderPageAboutRent(driver);
        rentForm.waitForLoadForm();
        rentForm.fillAboutRentForm(date, rentalPeriod);

        ConfirmOrderModal objConfirmOrderModal = new ConfirmOrderModal(driver);

        Assert.assertFalse(String.format(
                "Модалка не должна появляться для некорректных данных: date='%s', rentalPeriod='%s'", date, rentalPeriod
        ), objConfirmOrderModal.isModalDisplayed());
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
