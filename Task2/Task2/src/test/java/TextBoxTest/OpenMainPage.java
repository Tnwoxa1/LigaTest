package TextBoxTest;

import browser.Browser;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import page.MainPage;
import page.TextBox;

import static browser.Config.START_URL;

public class OpenMainPage {
    private WebDriver driver;
    private MainPage mainPage;
    private TextBox forms;
    @BeforeTest
    public void beforeTest(){
        driver = Browser.createDriver();
        mainPage = new MainPage(driver);
        forms = new TextBox(driver);
        mainPage.openURL(START_URL);
    }

    @Test
    public void step_1(){
        forms.setFullName("Kolupaev_Timofey_Vladimirovich");
        forms.setTextArea("Kolupaev_Timofey_Vladimirovich");
        forms.setPassword("123456");

        //Assert.assertEquals(mainPage.getCategoryCount(),COUNT_CATEGORY_CARDS);
    }
    @AfterTest
    public void afterTest(){
        driver.quit();
    }
}