package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class MainPage extends BasePage {
    //Вопросы
    private By questionButtons = By.className("accordion__button");
    //Ответы
    private By answers = By.className("accordion__panel");

    //Кнопка Заказать в хедере
    private By headerOrderButton = By.className("Button_Button__ra12g");
    //Кнопка заказать посередине страницы
    private By middleOrderButton = By.xpath(".//button[contains(@class,'Button_Middle__1CSJM')]");

    //Для дополнительного задания
    //Логотип самоката
    private By scooterLogo = By.className("Header_LogoScooter__3lsAR");
    //Логотип Яндекс
    private By yandexLogo = By.className("Header_LogoYandex__3TSOI");

    public MainPage (WebDriver driver) {
        super(driver);
    }

    public String clickQuestionAndGetAnswer(int index) {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(questionButtons));
        List<WebElement> questions = driver.findElements(questionButtons);
        List<WebElement> answersList = driver.findElements(answers);

        WebElement question = questions.get(index);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", question);
        wait.until(ExpectedConditions.elementToBeClickable(question));
        question.click();

        WebElement answer = answersList.get(index);
        wait.until(ExpectedConditions.visibilityOf(answer));
        return answer.getText();
    }

    public void clickHeaderOrderButton() {
        WebElement button = driver.findElement(headerOrderButton);
        wait.until(ExpectedConditions.visibilityOf(button));
        button.click();
    }

    public void clickMiddleOrderButton() {
        WebElement button = driver.findElement(middleOrderButton);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", button);
        wait.until(ExpectedConditions.elementToBeClickable(button));
        button.click();
    }

    //Для дополнительного задания
    public void clickScooterLogo() {
        driver.findElement(scooterLogo).click();
    }

    public void clickYandexLogoAndSwitchWindow() {
        String currentWindow = driver.getWindowHandle();
        driver.findElement(yandexLogo).click();

        wait.until(driver -> driver.getWindowHandles().size()>1);

        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(currentWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
    }

}
