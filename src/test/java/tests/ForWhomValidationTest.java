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
import pages.OrderPageForWhom;

@RunWith(Parameterized.class)
public class ForWhomValidationTest {
    private WebDriver driver;

    private final String firstName;
    private final String lastName;
    private final String address;
    private final String metroStation;
    private final String phoneNumber;

    public ForWhomValidationTest(String firstName, String lastName, String address, String metroStation, String phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.metroStation = metroStation;
        this.phoneNumber = phoneNumber;
    }

    @Parameterized.Parameters
    public static Object[][] fillForWhomData() {
        return new Object[][] {
                {"", "Иванова", "Пушкина 48", "Комсомольская", "+79389987738"},
                {"Анастасия", "", "Пушкина 48", "Комсомольская", "+79389987738"},
                {"Анастасия", "Иванова", "", "Комсомольская", "+79389987738"},
                {"Анастасия", "Иванова", "Пушкина 48", "", "+79389987738"},
                {"Анастасия", "Иванова", "Пушкина 48", "Комсомольская", ""},
        };
    }

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.get("https://qa-scooter.praktikum-services.ru/order");
    }

    @Test
    public void shouldShowValidationErrorForInvalidOrderData() {
        OrderPageForWhom objOrderPageForWhom = new OrderPageForWhom(driver);
        objOrderPageForWhom.waitForLoadForm();
        objOrderPageForWhom.acceptCookie();
        objOrderPageForWhom.fillForWhomForm(firstName, lastName, address, metroStation, phoneNumber);
        Assert.assertTrue(String.format
                        ("Ошибка валидации не появилась для данных: firstName='%s', lastName='%s', address='%s', metro='%s', phone='%s'",
                                firstName, lastName, address, metroStation, phoneNumber ),
                objOrderPageForWhom.isAnyErrorDisplayed()
        );

    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
