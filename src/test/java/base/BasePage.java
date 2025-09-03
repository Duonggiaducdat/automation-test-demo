package base;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Random;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        this.actions = new Actions(driver);
    }

    public void clickElement(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.click();
    }

    public void clickWithActions(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        actions.moveToElement(element).click().perform();
    }

    public void clickWithJS(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }


    public void moveAsJavascript(By locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(false);", getElement(locator));
    }

    public List<WebElement> getElements(By locator) {
        List<WebElement> elements = driver.findElements(locator);
        return elements;
    }

    public void sendKeysElement(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        actions.moveToElement(element).click().sendKeys(text).perform();
    }

    public void clearText(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        if ((element.getAttribute("value")) != null) {
            actions.moveToElement(element).click().perform();
            getElement(locator).sendKeys(Keys.CONTROL, "a");
            getElement(locator).sendKeys(Keys.DELETE);
        }
    }

    public void waitForLocator(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                webDriver -> ((JavascriptExecutor) webDriver)
                        .executeScript("return document.readyState").equals("complete"));
    }


    public String getText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    public WebElement getElement(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public void moveToCenter(By locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].style.left = 'calc(50% - 80px)';", getElement(locator));
    }

    public WebElement clickRandomElement(List<WebElement> elements) {
        if (elements.isEmpty()) {
            System.out.println("Danh sách rỗng, không thể chọn random!");
        }
        Random rand = new Random();
        int index = rand.nextInt(elements.size());
        WebElement element = elements.get(index);
        wait.until(ExpectedConditions.visibilityOf(elements.get(0)));
        actions.moveToElement(element).click().perform();
        return element;
    }

    public void checkError(By locator, String text) {
        sendKeysElement(locator, text);
        getElement(locator).sendKeys(Keys.CONTROL, "a");
        getElement(locator).sendKeys(Keys.DELETE);
        clickElement(locator);
    }

    public String getAttributeValue(By locator, String attributeName) {
        return getElement(locator).getAttribute(attributeName);
    }

    public By formatLocator(String locator, String value) {
        return By.xpath(String.format(locator, value));
    }

    public String checkRedirectNewTab(By locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(false);", getElement(locator));
        clickElement(locator);
        String originalWindow = driver.getWindowHandle();
        if (driver.getWindowHandles().size() > 1) {
            for (String windowHandle : driver.getWindowHandles()) {
                if (!originalWindow.equals(windowHandle)) {
                    driver.switchTo().window(windowHandle);
                    String newWindow = driver.getCurrentUrl();
                    return newWindow;
                }
            }
            return ("fail");
        } else {
            String newWindow = driver.getCurrentUrl();
            return newWindow;
        }
    }
}
