package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OrderPage {

    private final WebDriver driver;


    // Поле формы для кого самокат
    private final By nameFiled = By.cssSelector("input[placeholder='* Имя']");
    private final By surnameFiled = By.cssSelector("input[placeholder='* Фамилия']");
    private final By adressFiled = By.cssSelector("input[placeholder='* Адрес: куда привезти заказ']");
    private final By metroFiled = By.cssSelector("input[placeholder='* Станция метро']");
    private final By phoneFiled = By.cssSelector("input[placeholder='* Телефон: на него позвонит курьер']");
    private final By getButtonTop = By.cssSelector(".Button_Button__ra12g");
    private final By getButtonDown = By.cssSelector(".Home_FinishButton__1_cWm");
    private final By nextButton = By.cssSelector(".Button_Button__ra12g.Button_Middle__1CSJM");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }


    // Метод заполнения первой части
    public void fillFirsPart(String name, String surname, String adress, String metro, String phone) {
        driver.findElement(nameFiled).sendKeys(name);
        driver.findElement(surnameFiled).sendKeys(surname);
        driver.findElement(adressFiled).sendKeys(adress);
        driver.findElement(metroFiled).sendKeys(metro);
        driver.findElement(By.className("select-search__select")).click();
        driver.findElement(phoneFiled).sendKeys(phone);
    }


    //локатор поика кнопки свверху
    public void clickGetButtonTop() {
        driver.findElement(getButtonTop).click();
    }

    //локатор поиска кнопки снизу
    public void clickGetButtonDown() {
        WebElement element = driver.findElement(getButtonDown);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
        element.click();
    }

    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }


}

