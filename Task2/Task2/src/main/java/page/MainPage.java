package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import page.BasePage;

/**
 * Класс для стартовой страницы
 */
public class MainPage extends BasePage {
    /**
     * Конструктор класса, позволяет передевать экземпляр драйвера на наследуюемые страницы
     * @param driver
     */
    public MainPage(WebDriver driver) {
        super(driver);
    }

}
