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
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import pages.*;

@RunWith(Parameterized.class)
public class OrderTest {
    private WebDriver driver;

    private final String firstName;
    private final String lastName;
    private final String address;
    private final String metroStation;
    private final String phoneNumber;
    private final String date;
    private final String rentalPeriod;

    public OrderTest(String firstName, String lastName, String address, String metroStation, String phoneNumber, String date, String rentalPeriod) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.metroStation = metroStation;
        this.phoneNumber = phoneNumber;
        this.date = date;
        this.rentalPeriod = rentalPeriod;
    }

    private void makeOrder() {
        OrderPageForWhom objOrderPageForWhom = new OrderPageForWhom(driver);
        objOrderPageForWhom.waitForLoadForm();
        objOrderPageForWhom.fillForWhomForm(firstName, lastName, address, metroStation, phoneNumber);

        OrderPageAboutRent objOrderPageAboutRent = new OrderPageAboutRent(driver);
        objOrderPageAboutRent.waitForLoadForm();
        objOrderPageAboutRent.fillAboutRentForm(date, rentalPeriod);

        ConfirmOrderModal objConfirmOrderModal = new ConfirmOrderModal(driver);
        objConfirmOrderModal.waitForConfirmModal();
        objConfirmOrderModal.confirmOrder();

        OrderConfirmedModal objOrderConfirmedModal = new OrderConfirmedModal(driver);
        objOrderConfirmedModal.waitForModalLoad();
        Assert.assertTrue("Ошибка: заказ не оформлен",objOrderConfirmedModal.isSuccessMessageDisplayed());
    }


    @Parameterized.Parameters
    public static Object[][] fillForWhomData() {
        return new Object[][] {
                {"Анастасия", "Иванова", "Пушкина 48", "Комсомольская", "+79389987738", "01.02.2026", "двое суток"},
                {"Иван", "Демидов", "Ленина 5", "Преображенская площадь", "89389987738", "10.02.2026", "семеро суток"},
        };
    }

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
//        FirefoxOptions options = new FirefoxOptions();
//        options.setBinary("/Applications/Firefox.app/Contents/MacOS/firefox");
//
//        WebDriverManager.firefoxdriver().setup();
//        driver = new FirefoxDriver(options);

        driver.get("https://qa-scooter.praktikum-services.ru/");
    }

    @Test
    public void orderFromHeaderButton() {
        MainPage objMainPage = new MainPage(driver);
        objMainPage.acceptCookie();
        objMainPage.clickHeaderOrderButton();
        makeOrder();
    }

    @Test
    public void orderFromMiddleButton() {
        MainPage objMainPage = new MainPage(driver);
        objMainPage.acceptCookie();
        objMainPage.clickMiddleOrderButton();
        makeOrder();
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
