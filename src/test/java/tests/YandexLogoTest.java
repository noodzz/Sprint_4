package tests;

import org.junit.Assert;
import org.junit.Test;
import pages.MainPage;
import utils.Urls;

public class YandexLogoTest extends BaseTest {
    private final String expectedLink = "https://ya.ru/";

    @Test
    public void checkRedirect() {
        driver.get(Urls.BASE);
        MainPage objMainPage = new MainPage(driver);

        objMainPage.clickYandexLogoAndSwitchWindow();
        Assert.assertEquals("Открылась другая ссылка", expectedLink, driver.getCurrentUrl());
    }

}
