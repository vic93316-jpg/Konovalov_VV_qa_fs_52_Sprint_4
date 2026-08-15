package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RentalPage {
    private final By dateFiled = By.cssSelector("input[placeholder='* Когда привезти самокат']");
    private final By dropdownMenu = By.className("Dropdown-root");
    private final By colorCheckboxBlack = By.cssSelector("#black");
    private final By colorCheckboxGrey = By.cssSelector("#grey");
    private final By comentFiled = By.cssSelector("input[placeholder='Комментарий для курьера']");

    private final WebDriver driver;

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

    public void dropdownArrow() {
        WebElement element = driver.findElement(By.cssSelector(".Dropdown-arrow"));
        element.click();
    }

    public void orderButton() {
        WebElement element = driver.findElement(By.cssSelector(".Button_Button__ra12g.Button_Middle__1CSJM:nth-child(2)"));
        element.click();
    }

    public boolean question() {
        WebElement element = driver.findElement(By.className("Order_ModalHeader__3FDaJ"));
        return element.isDisplayed();
    }

    public class OrderModal {
        public void yesButton() {
            WebElement element = driver.findElement(By.xpath("//div[5]/div[2]/button[2]"));
            element.click();
        }
    }


}
