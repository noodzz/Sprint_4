package tests;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import pages.OrderPageForWhom;
import utils.Urls;

@RunWith(Parameterized.class)
public class ForWhomValidationTest extends BaseTest {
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

    @Parameterized.Parameters(name = "Тестовые данные: {0}, {1}, {2}, {3}, {4}")
    public static Object[][] fillForWhomData() {
        return new Object[][] {
                {"", "Иванова", "Пушкина 48", "Комсомольская", "+79389987738"},
                {"Анастасия", "", "Пушкина 48", "Комсомольская", "+79389987738"},
                {"Анастасия", "Иванова", "", "Комсомольская", "+79389987738"},
                {"Анастасия", "Иванова", "Пушкина 48", "", "+79389987738"},
                {"Анастасия", "Иванова", "Пушкина 48", "Комсомольская", ""},
        };
    }

    @Test
    public void shouldShowValidationErrorForInvalidOrderData() {
        driver.get(Urls.ORDER);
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
}
