package page;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {

    private By userName = By.id("basic_username");
    private By passWord = By.id("basic_password");
    private By btnLogin = By.xpath("//span[text()='Login']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        sendKeysElement(userName, username);
        sendKeysElement(passWord, password);
        clickElement(btnLogin);
    }

}
