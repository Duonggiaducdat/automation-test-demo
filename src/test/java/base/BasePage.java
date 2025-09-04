package base;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        this.actions = new Actions(driver);
    }

    /**
     * Chờ và trả về element hiển thị trên trang
     *
     * @param locator By locator
     * @return WebElement
     */
    public WebElement waitForElementVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Mở URL trong tab mới và trả về handle của tab mới
     *
     * @param url URL cần mở
     * @return Handle của tab mới
     */
    public String openNewTab(String url) {
        String newWindow = driver.switchTo().newWindow(WindowType.TAB).getWindowHandle();
        driver.navigate().to(url);
        return newWindow;
    }

    /**
     * Chờ element có thể click được
     *
     * @param locator By locator
     * @return WebElement
     */
    public WebElement waitForElementClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Chờ element biến mất khỏi DOM hoặc invisible
     *
     * @param locator By locator
     * @return true nếu element biến mất
     */
    public boolean waitForElementInvisible(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Chờ tất cả element hiển thị và trả về danh sách
     *
     * @param locator By locator
     * @return List<WebElement>
     */
    public List<WebElement> waitForAllElementsVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    /**
     * Chờ tất cả element tồn tại trong DOM
     *
     * @param locator By locator
     * @return List<WebElement>
     */
    public List<WebElement> waitForAllElementsPresent(By locator) {
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }

    /**
     * Chờ element tồn tại trong DOM
     *
     * @param locator By locator
     * @return WebElement
     */
    public WebElement waitForElementPresent(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Click vào element sau khi chờ element có thể click
     *
     * @param locator By locator
     */
    public void clickElement(By locator) {
        waitForElementClickable(locator).click();
    }

    /**
     * Click element bằng Actions (move tới rồi click)
     *
     * @param locator By locator
     */
    public void clickWithActions(By locator) {
        waitForLocator(locator);
        actions.moveToElement(driver.findElement(locator)).click().perform();
    }

    /**
     * Click element bằng Javascript
     *
     * @param locator By locator
     */
    public void clickWithJS(By locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", waitForElementPresent(locator));
    }

    /**
     * Scroll container element xuống thêm một khoảng pixels.
     * @param locator By locator của container scroll
     * @param pixels Số pixel muốn scroll xuống
     */
    public void scrollContainerByPixels(By locator, int pixels) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollTop += arguments[1];", waitForElementVisible(locator), pixels);
    }

    /**
     * Cuộn trang sao cho element xuất hiện phía dưới viewport
     *
     * @param locator By locator
     */
    public void moveAsJavascriptFalse(By locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(false);", waitForElementClickable(locator));
    }

    /**
     * Lấy tất cả element theo locator
     *
     * @param locator By locator
     * @return List<WebElement>
     */
    public List<WebElement> getElements(By locator) {
        List<WebElement> elements = driver.findElements(locator);
        return elements;
    }

    /**
     * Nhập text vào input sau khi move tới element
     *
     * @param locator By locator
     * @param text    Text cần nhập
     */
    public void sendKeysElement(By locator, String text) {
        actions.moveToElement(waitForElementPresent(locator)).click().sendKeys(text).perform();
    }

    /**
     * Xóa text trong input nếu có
     *
     * @param locator By locator
     */
    public void clearText(By locator) {
        if ((waitForElementClickable(locator).getAttribute("value")) != null) {
            actions.moveToElement(waitForElementClickable(locator)).click().perform();
            waitForElementVisible(locator).sendKeys(Keys.CONTROL, "a");
            waitForElementVisible(locator).sendKeys(Keys.DELETE);
        }
    }

    /**
     * Chờ element có thể click được
     *
     * @param locator By locator
     */
    public void waitForLocator(By locator) {
        waitForElementClickable(locator);
    }

    // Chờ trang load xong
    public void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                webDriver -> ((JavascriptExecutor) webDriver)
                        .executeScript("return document.readyState").equals("complete"));
    }

    /**
     * Lấy text của element
     *
     * @param locator By locator
     * @return String text của element
     */
    public String getText(By locator) {
        return waitForElementVisible(locator).getText();
    }

//    public WebElement getElement(By locator) {
//        WebElement element =  wait.until(ExpectedConditions.presenceOfElementLocated(locator));
//        return element;
//    }

    /**
     * Move element tới vị trí trung tâm màn hình (CSS left)
     *
     * @param locator By locator
     */
    public void moveToCenter(By locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].style.left = 'calc(50% - 80px)';", waitForElementClickable(locator));
    }

    /**
     * Click random 1 element trong danh sách
     *
     * @param elements List<WebElement>
     * @return WebElement được click
     */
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

    /**
     * Kiểm tra lỗi input, gửi text rồi xóa đi và click lại
     *
     * @param locator By locator
     * @param text    Text để test lỗi
     */
    public void checkError(By locator, String text) {
        sendKeysElement(locator, text);
        waitForElementVisible(locator).sendKeys(Keys.CONTROL, "a");
        waitForElementVisible(locator).sendKeys(Keys.DELETE);
        clickElement(locator);
    }

    /**
     * Lấy giá trị attribute của element
     *
     * @param locator       By locator
     * @param attributeName tên attribute
     * @return giá trị attribute
     */
    public String getAttributeValue(By locator, String attributeName) {
        return waitForElementPresent(locator).getAttribute(attributeName);
    }

    /**
     * Format locator với String value
     *
     * @param locator String xpath có %s
     * @param value   giá trị thay %s
     * @return By locator
     */
    public By formatLocator(String locator, String value) {
        return By.xpath(String.format(locator, value));
    }

    /**
     * Format locator với int value
     *
     * @param locator String xpath có %d
     * @param value   giá trị thay %d
     * @return By locator
     */
    public By formatLocatorInt(String locator, int value) {
        return By.xpath(String.format(locator, value));
    }

    /**
     * Click element và kiểm tra redirect sang tab mới
     *
     * @param locator By locator
     * @return URL của tab mới hoặc "fail" nếu không có tab mới
     */
    public String checkRedirectNewTab(By locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(false);", waitForElementVisible(locator));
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
