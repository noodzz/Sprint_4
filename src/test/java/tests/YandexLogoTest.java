package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.MainPage;

public class YandexLogoTest {
    private WebDriver driver;

    private final String expectedLink = "https://ya.ru/";

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.get("https://qa-scooter.praktikum-services.ru/order");
    }

    @Test
    public void checkRedirect() {
        MainPage objMainPage = new MainPage(driver);

        objMainPage.clickYandexLogoAndSwitchWindow();
        Assert.assertEquals("Открылась другая ссылка", expectedLink, driver.getCurrentUrl());
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
