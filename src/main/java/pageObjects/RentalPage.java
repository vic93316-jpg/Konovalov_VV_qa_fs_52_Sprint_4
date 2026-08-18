package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RentalPage {
    private final By dateFiled = By.cssSelector("input[placeholder='* Когда привезти самокат']");
    private final By dropdownMenu = By.className("Dropdown-root");
    private final By colorCheckboxBlack = By.cssSelector("#black");
    private final By colorCheckboxGrey = By.cssSelector("#grey");
    private final By comentFiled = By.cssSelector("input[placeholder='Комментарий для курьера']");

    private final WebDriver driver;
    private final By yesButton = By.xpath("//button[normalize-space()='Да']");
    private final By orderButton = By.cssSelector(".Button_Button__ra12g.Button_Middle__1CSJM:nth-child(2)");
    private final By dropdownArrow = By.cssSelector(".Dropdown-arrow");
    private final By orderPlaced = By.xpath("//*[text()='Заказ оформлен']");

    public RentalPage(WebDriver driver) {
        this.driver = driver;
    }


    // Метод заполнения второй части
    public void fillSecondPart(String date, String period, String color, String coment) {
        driver.findElement(dateFiled).click();
        driver.findElement(By.className("react-datepicker__day--today")).click();
        driver.findElement(dropdownMenu).click();
        driver.findElement(By.cssSelector("div[class='Dropdown-option']:first-child")).click();
        if (color.equals("black")) {
            driver.findElement(colorCheckboxBlack).click();
        } else if (color.equals("grey")) {
            driver.findElement(colorCheckboxGrey).click();
        }
        driver.findElement(comentFiled).sendKeys(coment);
    }

    public void clickDropdownArrow() {
        driver.findElement(dropdownArrow).click();
    }

    public void clickOrderButton() {
        driver.findElement(orderButton).click();
    }

    public void clickYesButton() {
        driver.findElement(yesButton).click();
    }

    public boolean showOrderPlaced() {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions.visibilityOfElementLocated(orderPlaced));
        return driver.findElement(orderPlaced).isDisplayed();
    }


}
