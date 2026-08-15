import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import pageObjects.MainPage;
import pageObjects.OrderPage;
import pageObjects.RentalPage;

import java.util.Arrays;
import java.util.Collection;

@RunWith(Parameterized.class)

public class OrderRentalPageYandexSamokat {
    @Parameter()
    public String name;
    @Parameter(1)
    public String surname;
    @Parameter(2)
    public String adress;
    @Parameter(3)
    public String metro;
    @Parameter(4)
    public String phone;
    @Parameter(5)
    public String date;
    @Parameter(6)
    public String period;
    @Parameter(7)
    public String color;
    @Parameter(8)
    public String commet;
    @Parameter(9)
    public String buttonLocation;
    private WebDriver driver;
    private MainPage mainPage;
    private OrderPage orderPage;
    private RentalPage rentalPage;

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"Иван", "Петров", "ул. Ленина, 1", "Бульвар Рокоссовского", "+79991112233", "01.01.2026", "сутки", "black", "Без комментариев", "getButtonTop"},
                {"Мария", "Сидорова", "пр. Мира, 5", "Черкизовская", "+78885554433", "05.01.2026", "двое суток", "grey", "Позвонить за час", "getButtonDown"}
        });
    }

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://qa-scooter.praktikum-services.ru/");
        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);

    }

    @Test
    public void orderFlow() {
        if (buttonLocation.equals("getButtonTop")) {
            orderPage.getButtonTop();
        } else {
            orderPage.getButtonDown();
        }

        orderPage.fillFirsPart(name, surname, adress, metro, phone);
        orderPage.nextButton();

        rentalPage = new RentalPage(driver);
        rentalPage.fillSecondPart(date, period, color, commet);
        rentalPage.dropdownArrow();
        rentalPage.orderButton();
        RentalPage.OrderModal modal = rentalPage.new OrderModal();
        modal.yesButton();
        rentalPage.question();
    }

    @After
    public void teardown() {
        driver.quit();
    }
}



