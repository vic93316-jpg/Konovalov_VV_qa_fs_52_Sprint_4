package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class MainPage {


    private final WebDriver driver;

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    //Локатор для ответа
    public String getAnswer(int index) {
        return this.driver.findElement(By.id("accordion__panel-" + index)).getText();
    }

    //Локатор для вопроса
    public String getQuestion(int index) {
        return this.driver.findElement(By.id("accordion__heading-" + index)).getText();
    }


    // Метод прокрутки и клика по элементу

    public void clickToQuestion(int index) {
        WebElement element = this.driver.findElement(By.id("accordion__heading-" + index));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
        element.click();
    }

    // метод поиска ответа
    public boolean showToAnswer(int index) {
        WebElement element = this.driver.findElement(By.id("accordion__panel-" + index));
        return
                element.isDisplayed();


    }
}












