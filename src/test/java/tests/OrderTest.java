package tests;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import pages.*;
import utils.Urls;

@RunWith(Parameterized.class)
public class OrderTest extends BaseTest {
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


    @Parameterized.Parameters(name = "Тестовые данные: {0}, {1}, {2}, {3}, {4}, {5}, {6}")
    public static Object[][] fillForWhomData() {
        return new Object[][] {
                {"Анастасия", "Иванова", "Пушкина 48", "Комсомольская", "+79389987738", "01.02.2026", "двое суток"},
                {"Иван", "Демидов", "Ленина 5", "Преображенская площадь", "89389987738", "10.02.2026", "семеро суток"},
        };
    }

    @Test
    public void orderFromHeaderButton() {
        driver.get(Urls.BASE);
        MainPage objMainPage = new MainPage(driver);
        objMainPage.acceptCookie();
        objMainPage.clickHeaderOrderButton();
        makeOrder();
    }

    @Test
    public void orderFromMiddleButton() {
        driver.get(Urls.BASE);
        MainPage objMainPage = new MainPage(driver);
        objMainPage.acceptCookie();
        objMainPage.clickMiddleOrderButton();
        makeOrder();
    }

}
