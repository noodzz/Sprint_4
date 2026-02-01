package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.MainPage;

public class ScooterLogoTest {
    private WebDriver driver;

    private final String expectedLink = "https://qa-scooter.praktikum-services.ru/";

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.get("https://qa-scooter.praktikum-services.ru/order");
    }

    @Test
    public void checkRedirect() {
        MainPage objMainPage = new MainPage(driver);

        objMainPage.clickScooterLogo();
        Assert.assertEquals("Открылась другая ссылка: " + driver.getCurrentUrl(), expectedLink, driver.getCurrentUrl());
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
