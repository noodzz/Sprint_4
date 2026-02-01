package tests;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import pages.ConfirmOrderModal;
import pages.OrderPageAboutRent;
import pages.OrderPageForWhom;
import utils.Urls;

@RunWith(Parameterized.class)
public class AboutRentValidationTest extends BaseTest {
    private final String date;
    private final String rentalPeriod;

    public AboutRentValidationTest(String date, String rentalPeriod) {
        this.date = date;
        this.rentalPeriod = rentalPeriod;
    }

    @Parameterized.Parameters(name = "Тестовые данные: {0}, {1}")
    public static Object[][] data() {
        return new Object[][]{
                {"", "двое суток"},
                {"01.02.2026", ""},
        };
    }

    private void fillValidForWhomForm() {
        OrderPageForWhom objOrderPageForWhom = new OrderPageForWhom(driver);
        objOrderPageForWhom.waitForLoadForm();
        objOrderPageForWhom.acceptCookie();
        objOrderPageForWhom.fillForWhomForm("Анастасия", "Иванова", "Пушкина 48", "Комсомольская", "+79389987738");
    }

    @Test
    public void shouldValidateAboutRentForm() {
        driver.get(Urls.ORDER);
        fillValidForWhomForm(); // первая форма всегда валидная

        OrderPageAboutRent rentForm = new OrderPageAboutRent(driver);
        rentForm.waitForLoadForm();
        rentForm.fillAboutRentForm(date, rentalPeriod);

        ConfirmOrderModal objConfirmOrderModal = new ConfirmOrderModal(driver);

        Assert.assertFalse(String.format(
                "Модалка не должна появляться для некорректных данных: date='%s', rentalPeriod='%s'", date, rentalPeriod
        ), objConfirmOrderModal.isModalDisplayed());
    }

}
