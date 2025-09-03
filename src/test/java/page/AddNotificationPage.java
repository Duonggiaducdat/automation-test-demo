package page;

import base.BasePage;
import org.openqa.selenium.*;

import java.security.Key;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class AddNotificationPage extends BasePage {

    public AddNotificationPage(WebDriver driver) {
        super(driver);
    }
    private By ddlNotiType = By.xpath("//span[@class='ant-select-selection-search']");
    private By ddlNotiTypeItem = By.xpath("//span[@class='ant-select-selection-item']");

    private By ddlAllNotiType =By.xpath("//div[@class='rc-virtual-list-holder-inner']/child::div");
    private  By txtTitle = By.id("title");
    private By errorNameButton = By.xpath("//div[contains(text(),'Tên nút không được để trống')]");
    private By errorTitle = By.xpath("//div[contains(text(),'Tiêu đề không được để trống')]");
    private By errorLink = By.xpath("//div[contains(text(),'Link không được để trống')]");
    private By lblTitle =By.xpath("//div[@class='title___Lrw8U']");
    private By notiPhotoType = By.xpath("//div[@title='Thông báo ảnh']");
    private By tableTypes = By.xpath("//div[@class='rc-virtual-list-holder']");
    private By videoPreview = By.xpath("//div[@class='post-attachment-layout-video___1olxk']");
    private By btnInPreview =By.xpath("//a[@class='ant-btn ant-btn-primary ant-btn-lg primary___2c5PH']");
    private By inputUploadVideo = By.xpath("//span[text()='Thêm video']/parent::button/preceding-sibling::input");
    private By inputUploadPicture = By.xpath("//span[text()='Thêm ảnh']/parent::button/preceding-sibling::input");
    private By btnAddButton = By.xpath("//span[contains(text(),'Thêm nút')]");
    private By txtLink=By.id("bottom_url");
    private By picturePreview = By.xpath("//div[@class='card___3hDsv']");
    private By groupLink = By.xpath("//div[@class='container___5C6f2']/div");
    private By txtNameButton = By.xpath("//input[@placeholder='Nhập tên nút']");
    private By txtContent =  By.xpath("//div[@aria-placeholder='Nhập nội dung thông báo ']");
    private By txtmail =  By.xpath("//div[@class='flex___2TM1E']//div[@class='ant-select-selection-overflow']");

    private By btnSendNow = By.xpath("//div[@class='ant-space-item']//span[text()='Gửi ngay']");
    private By btnDraftSave = By.xpath("//span[text()='Lưu Nháp']");
    private By noticeMessageSendNow = By.xpath("//div[text()='Gửi thông báo thành công']");
    private By noticeMessageDraftSave = By.xpath("//div[text()='Lưu nháp thành công']");
    private By noticeMessageDelete = By.xpath("//div[text()='Xóa thông báo thành công']");
    private By btnCancel = By.xpath("//span[text()='Hủy']");
    private By btnNotiTemplate = By.xpath("//button[text()='Thông báo mẫu ']");
    private By ddlTemplate = By.xpath("//div[@class='item___YuVNm']");
    private By lblTitlePopup = By.xpath("//div[@class='ant-modal-confirm-body']");
    private By lblcontentPopup = By.xpath("//div[@class='ant-modal-confirm-content']");
    private By lblcontentInPreview = By.xpath("//div[@class='content___D8DiB']//div[@class='editor_inner___3lMZ4']");
    private By btnCancelPopup = By.xpath("//div[@class='ant-modal-confirm-btns']//span[text()='Hủy']");
    private By btnContinuePopup =By.xpath("//div[@class='ant-modal-confirm-btns']//span[text()='Tiếp tục']");
    private By popup = By.xpath("//div[@class='ant-modal-body']");
    private By image = By.xpath("//img[@class='ant-image-img image___1VrPo']");
    private By imageInPreview = By.xpath("//div[@class='media___15MIe']//img");
    private By txtStaff = By.xpath("//span[@class='fanpage_tag_content___Ct7av']");
    private By btnSetNotification = By.xpath("//span[text()='Đặt lịch']");
    private By txtDate = By.id("date");
    private By txtTime = By.id("time");
    private By lblFile = By.xpath("//article[text()='File phương tiện']");
    public String getStaff(){
        return getElement(txtStaff).getText();
    }
    public void clickFile(){
        clickElement(lblFile);
    }
    public void setDate(){
        clickElement(txtDate);
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        String date = tomorrow.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        sendKeysElement(txtDate,date);
        getElement(txtDate).sendKeys(Keys.ENTER);
    }
    public String getImageInPreview(){
        return getElement(imageInPreview).getAttribute("src");
    }
    public boolean imageInPreview(){
        if(getElements(imageInPreview).isEmpty()){
            return false;
        }
        return true;
    }
    public String getContentInPreview(){
        return getElement(lblcontentInPreview).getText();
    }
    public String getDate(){
        return getElement(txtDate).getAttribute("value");
    }
    public void setTime(){
        clickElement(txtTime);
        LocalTime timeNow = LocalTime.now();
        String time = timeNow.format(DateTimeFormatter.ofPattern("HH:mm"));
        sendKeysElement(txtTime,time);
        getElement(txtTime).sendKeys(Keys.ENTER);
    }
    public String getTime(){
        return getElement(txtTime).getAttribute("value");
    }
    public void clickSetNotification() {
        clickElement(btnSetNotification);
    }
    public void clickCancelPopup() {
        clickElement(btnCancelPopup);
    }
    public String getImage(){
        return getElement(image).getAttribute("src");
    }
    public void clickContinuePopup() {
        clickElement(btnContinuePopup);
    }
    public String getTitlePopup(){
        return getElement(lblTitlePopup).getText();
    }
    public String getcontentPopup(){
        waitForLocator(popup);
        waitForPageLoad();
        return getElement(lblcontentPopup).getText();
    }

    private By getNotiRecipientLocator(String objectType) {
        By locator = By.xpath(String.format("//span[text()='%s']", objectType));
        moveAsJavascript(locator);
        return locator;
    }

    public void clickNotiRecipient(String objectType){
        clickElement(getNotiRecipientLocator(objectType));
    }
    public void clickNotiTemplate(){
        waitForPageLoad();
        clickElement(btnNotiTemplate);
    }
    public void clickSendNow(){
        clickElement(btnSendNow);
        waitForPageLoad();
    }
    public void clickCancel(){
        clickElement(btnCancel);
    }
    public void clickDraftSave(){
        clickElement(btnDraftSave);
    }
    public void recipientChoice(List<String> recipients){
        moveAsJavascript(txtmail);
        for (String recipient : recipients){
            sendKeysElement(txtmail,recipient);
            By onlyChoic = By.xpath(String.format("//p[text()='%s']",recipient));
            clickElement(onlyChoic);
        }

    }
    public void clickNotiType(){
        clickElement(ddlNotiType);
    }
    public String getRandomNotiType(){
        WebElement element = clickRandomElement(getElements(ddlAllNotiType));
        return element.getAttribute("title");
    }
    public String getRandomTemplate(){
        WebElement element = clickRandomElement(getElements(ddlTemplate));
        return element.getText();
    }

    public String getNotiType(String type){
        By element = By.xpath(String.format("//div[@title='%s']", type));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", getElement(element));
        clickElement(element);
        return getElement(element).getAttribute("title");
    }
    public void clickNotiTypeTemplate(String type){
        By element = By.xpath(String.format("//div[@class='container___3kBi3']//div[text()='%s']", type));
        clickElement(element);
    }

    public String getTextNotiType() {
        String nameType = getElement(ddlNotiTypeItem).getAttribute("title");
        return nameType;
    }

    public void clickNotiPhotoType(){
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollTop= arguments[0].scrollTop + 200;", getElement(tableTypes));
        clickElement(notiPhotoType);

    }

    public String getTitle(){
        waitForPageLoad();
        return getElement(txtTitle).getAttribute("value");
    }
    public String verifyTitleField(){
        checkError(txtTitle,"Abc");
        return getText(errorTitle);
    }
    public String setTitle(){
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(false);", getElement(txtTitle));
        clearText(txtTitle);
        sendKeysElement(txtTitle,"Test Title " + UUID.randomUUID().toString().substring(0, 4));
        return getElement(txtTitle).getAttribute("value");
    }
    public void test() throws InterruptedException {
        clickElement(btnAddButton);
        moveAsJavascript(btnSetNotification);
        Thread.sleep(5000);
        getElement(txtTitle).sendKeys("asdsad");
        clickElement(txtTitle);
        getElement(txtTitle).clear();
        Thread.sleep(5000);
    }
    public void setContent(String input){
        clearText(txtContent);
        sendKeysElement(txtContent,input);
    }
    public String getContent(){
        return getElement(txtContent).getText();
    }

    public String getMaxLengthTitle(){
        return getAttributeValue(txtTitle,"maxlength");
    }
    public String getMaxLengthNameButton(){
       return getElement(txtNameButton).getAttribute("maxlength");
    }

    public String getTitlePreview(){
        return getElement(lblTitle).getText();
    }
    public void AddVideo(String filePath){
        driver.findElement(inputUploadVideo).sendKeys(filePath);
    }
    public boolean checkVideoPreview(){
        try {
            getElement(videoPreview);
            return true;
        }catch (TimeoutException e){
            return false;
        }
    }
    public void clickAddButton(){
        clickElement(btnAddButton);
    }
    public String verifyLinkField(){
        checkError(txtLink,"abc");
        return getText(errorLink);
    }

    public  void addPicture(String path){
        driver.findElement(inputUploadPicture).sendKeys(path);
    }
    public boolean checkBtnInPreview(){
        waitForPageLoad();
        if(getElements(btnInPreview).isEmpty()){
            return false;
        }else{
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", getElement(btnInPreview));
            return true;
        }

//        try {
//            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", getElement(btnInPreview));
//            return true;
//        }catch (TimeoutException e){
//            return false;
//        }
    }
    public String checkRedirectAsPicture(){
         return checkRedirectNewTab(picturePreview);
    }
    public String checkRedirectAsButton(){
        return checkRedirectNewTab(btnInPreview);
    }
    public void clickLink(){
        clickElement(txtLink);
    }
    public String randomLink(){
        clickRandomElement(getElements(groupLink));
        return getElement(txtLink).getAttribute("value");
    }
    public String verifyNameButtonField(){
        checkError(txtNameButton,"abc");
        return getText(errorNameButton);
    }

    public void clickNameButton(){
        clickElement(txtNameButton);
    }

    public void setNameButton(){
        clearText(txtNameButton);
        sendKeysElement(txtNameButton,"Check input");
    }

}
