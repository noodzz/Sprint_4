package tests;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import pages.BasePage;
import pages.TrackPage;
import utils.Urls;

@RunWith(Parameterized.class)
public class TrackTest extends BaseTest {
    private final String trackNumber;
    private final String expectedLink = "https://qa-scooter.praktikum-services.ru/track";

    public TrackTest(String trackNumber) {
        this.trackNumber = trackNumber;
    }

    @Parameterized.Parameters(name = "Тестовые данные: {0}")
    public static Object[][] getTrackNumberData() {
        return new Object[][] {
                {"0"},
                {"dkkd"},
                {"999999999"}
        };
    }

    @Test
    public void checkURL() {
        driver.get(Urls.BASE);
        BasePage objBasePage = new BasePage(driver);
        objBasePage.trackOrder(trackNumber);

        String actualLink = driver.getCurrentUrl();
        Assert.assertEquals(expectedLink + "?t=" + trackNumber, actualLink);
    }

    @Test
    public void checkError() {
        driver.get(Urls.BASE);
        BasePage objBasePage = new BasePage(driver);
        objBasePage.trackOrder(trackNumber);

        TrackPage objTrackPage = new TrackPage(driver);
        objTrackPage.waitForLoad();
        Assert.assertTrue(objTrackPage.isErrorDisplayed());
    }

}
