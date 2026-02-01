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
import pages.BasePage;
import pages.MainPage;
import pages.TrackPage;

@RunWith(Parameterized.class)
public class TrackTest {
    private WebDriver driver;

    private final String trackNumber;
    private final String expectedLink = "https://qa-scooter.praktikum-services.ru/track";

    public TrackTest(String trackNumber) {
        this.trackNumber = trackNumber;
    }

    @Parameterized.Parameters
    public static Object[][] getTrackNumberData() {
        return new Object[][] {
                {"0"},
                {"dkkd"},
                {"999999999"}
        };
    }

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.get("https://qa-scooter.praktikum-services.ru/");
    }

    @Test
    public void checkURL() {
        BasePage objBasePage = new BasePage(driver);
        objBasePage.trackOrder(trackNumber);

        String actualLink = driver.getCurrentUrl();
        Assert.assertEquals(expectedLink + "?t=" + trackNumber, actualLink);
    }

    @Test
    public void checkError() {
        BasePage objBasePage = new BasePage(driver);
        objBasePage.trackOrder(trackNumber);

        TrackPage objTrackPage = new TrackPage(driver);
        objTrackPage.waitForLoad();
        Assert.assertTrue(objTrackPage.isErrorDisplayed());
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
