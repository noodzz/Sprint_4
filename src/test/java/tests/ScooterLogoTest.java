package tests;

import org.junit.Assert;
import org.junit.Test;
import pages.MainPage;
import utils.Urls;

public class ScooterLogoTest extends BaseTest{
    private final String expectedLink = Urls.BASE;

    @Test
    public void checkRedirect() {
        driver.get(Urls.ORDER);
        MainPage objMainPage = new MainPage(driver);

        objMainPage.clickScooterLogo();
        Assert.assertEquals("Открылась другая ссылка: " + driver.getCurrentUrl(), expectedLink, driver.getCurrentUrl());
    }

}
