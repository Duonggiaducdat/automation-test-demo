package testscript;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import page.*;
import provider.NotificationData;

import java.nio.file.Path;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class NotificationManagementTest extends BaseTest {
    LoginPage loginPage;
    HomePage homePage;
    AddNotificationPage addNotificationPage;
    NotificationManagementPage notificationManagementPage;
    NotificationDetailPage notificationDetailPage;
    private static String draftTitle;
    private static String title;
    private static String notiList;
    private static String titleName;
    private static String contentName;
    private static String srcImage;
    private static String staff;
    private static String typeName;
    private static String date;
    private static String time;

    @BeforeMethod
    @Parameters({"username", "password"})
    public void setUplogin(@Optional("qc.kietht5") String username, @Optional("1") String password) {
        loginPage = new LoginPage(getDriver());
        homePage = new HomePage(getDriver());
        addNotificationPage = new AddNotificationPage(getDriver());
        notificationManagementPage = new NotificationManagementPage(getDriver());
        notificationDetailPage = new NotificationDetailPage(getDriver());
        loginPage.login(username, password);
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(20));
        wait.until(ExpectedConditions.urlContains("https://portal-sop-uat.fpt.vn/trang-chu"));
        homePage.clickMenuAdmin();
        homePage.clickSystemConfig();
        homePage.clickNotification();
        notiList = getDriver().getCurrentUrl();

    }

    @Test(dataProvider = "typeProvider", dataProviderClass = NotificationData.class) // TC_01
    public void verifySelectNotificationType(String type) {
        notificationManagementPage.clickAddNoti();
        addNotificationPage.clickNotiType();
        String notiType = addNotificationPage.getNotiType(type);
        List<String> types = Arrays.asList(
                "Bản cập nhật mới",
                "Tính năng mới",
                "Bảo trì hệ thống",
                "Khảo sát"
        );
        String title = addNotificationPage.getTitle();
        if (types.contains(notiType)) {
            Assert.assertEquals(title, notiType);
        } else {
            Assert.assertTrue(title.isEmpty());
        }
        Assert.assertEquals(addNotificationPage.getTextNotiType(), notiType);
    }

    @Test // TC_02
    public void verifyInputTitle() {
        notificationManagementPage.clickAddNoti();
        Assert.assertEquals(addNotificationPage.getMaxLengthTitle(), "150", "Validate sai request");
        Assert.assertEquals(addNotificationPage.verifyTitleField(), "Tiêu đề không được để trống");
        addNotificationPage.setTitle();
        String title = addNotificationPage.getTitle();
        String titlePreview = addNotificationPage.getTitlePreview();
        Assert.assertEquals(title, titlePreview);
        addNotificationPage.clickNotiType();
        addNotificationPage.getNotiType("Thông báo ảnh");
        addNotificationPage.setTitle();
        Assert.assertTrue(addNotificationPage.getTitlePreview().isEmpty());
    }

    @Test(dataProvider = "videoProvider", dataProviderClass = NotificationData.class) // TC_05
    public void verifyUploadVideoSuccessfully(Path path) {
        notificationManagementPage.clickAddNoti();
        addNotificationPage.AddVideo(path.toString());
        Assert.assertTrue(addNotificationPage.checkVideoPreview());
    }

    @Test(dataProvider = "pictureProvider", dataProviderClass = NotificationData.class) // TC_06
    public void verifyAddButtonForImageNotification(Path path) {
        // Expected: Link is required, redirect works, button not shown in preview.
        notificationManagementPage.clickAddNoti();
        addNotificationPage.clickNotiType();
        addNotificationPage.getNotiType("Thông báo ảnh");
        addNotificationPage.clickAddButton();
        Assert.assertEquals(addNotificationPage.verifyLinkField(), "Link không được để trống");
        addNotificationPage.addPicture(path.toString());
        addNotificationPage.clickLink();
        String link = addNotificationPage.randomLink();
        Assert.assertFalse(addNotificationPage.checkBtnInPreview());
        Assert.assertEquals(link, addNotificationPage.checkRedirectAsPicture());
    }

    @Test(dataProvider = "typeProvider", dataProviderClass = NotificationData.class) // TC_07
    public void verifyAddButtonForOtherNotification(String type) {
        // Expected: Button displayed below content/media, redirect works.
        notificationManagementPage.clickAddNoti();
        addNotificationPage.clickNotiType();
        addNotificationPage.getNotiType(type);
        addNotificationPage.clickAddButton();
        addNotificationPage.setTitle();
        Assert.assertEquals(addNotificationPage.getMaxLengthNameButton(), "125", "Validate sai request");
        Assert.assertEquals(addNotificationPage.verifyNameButtonField(), "Tên nút không được để trống");
        Assert.assertEquals(addNotificationPage.verifyLinkField(), "Link không được để trống");
        addNotificationPage.clickLink();
        String link = addNotificationPage.randomLink();
        addNotificationPage.setNameButton();
        Assert.assertTrue(addNotificationPage.checkBtnInPreview());
        Assert.assertEquals(link, addNotificationPage.checkRedirectAsButton());

    }

    @Test(dataProvider = "recipientProvider", dataProviderClass = NotificationData.class) // TC_09
    public void sendNotificationToEmployee(String recipient, String[] accounts) {
        notificationManagementPage.clickAddNoti();
        addNotificationPage.clickNotiType();
        addNotificationPage.getRandomNotiType();
        addNotificationPage.setTitle();
        addNotificationPage.setContent("Check content");
        addNotificationPage.clickNotiRecipient(recipient);
        addNotificationPage.recipientChoice(Arrays.asList(accounts));
        addNotificationPage.clickSendNow();
        Assert.assertEquals(notificationManagementPage.getNotiMessage(), "Gửi thông báo thành công");

    }

    @Test // TC_12 (Draft)
    public void saveDraftNotificationSuccessfully() {
        notificationManagementPage.clickAddNoti();
        draftTitle = addNotificationPage.setTitle();
        addNotificationPage.clickDraftSave();
        Assert.assertEquals(notificationManagementPage.getNotiMessage(), "Lưu nháp thành công");
        String createDate = notificationManagementPage.getCreateDate(draftTitle);
        String creator = notificationManagementPage.getCreator(draftTitle);
        notificationManagementPage.clickDetail(draftTitle);
        Assert.assertEquals(notificationDetailPage.getValueTitle(), draftTitle);
        Assert.assertEquals(notificationDetailPage.getValueStatus(), "Lưu nháp");
        Assert.assertEquals(notificationDetailPage.getValueCreateDate(), createDate);
        Assert.assertEquals(notificationDetailPage.getValueCreator(), creator);
    }

    @Test(dataProvider = "typeProvider", dataProviderClass = NotificationData.class) // TC_13 (Schedule)
    public void scheduleNotificationSuccessfully(String type) {
        notificationManagementPage.clickAddNoti();
        addNotificationPage.clickNotiTemplate();
        addNotificationPage.clickNotiTypeTemplate(type);
        addNotificationPage.clickNotiTemplate();
        addNotificationPage.setTitle();
        addNotificationPage.clickFile();
        addNotificationPage.clickNotiRecipient("Nhân viên");
        addNotificationPage.recipientChoice(Arrays.asList("kietht5@fpt.com"));
        typeName = addNotificationPage.getTextNotiType();
        titleName = addNotificationPage.getTitle();
        contentName = addNotificationPage.getContent();
        srcImage = addNotificationPage.getImage();
        staff = addNotificationPage.getStaff();
        addNotificationPage.clickSetNotification();
        addNotificationPage.setDate();
        addNotificationPage.setTime();
        date = addNotificationPage.getDate();
        time = addNotificationPage.getTime();
        addNotificationPage.clickSendNow();
        Assert.assertEquals(notificationManagementPage.getNotiMessage(), "Lên lịch thành công");
        String createDate = notificationManagementPage.getCreateDate(titleName);
        String creator = notificationManagementPage.getCreator(titleName);
        String sendDate = notificationManagementPage.getSendDate(titleName);
        notificationManagementPage.clickDetail(titleName);
        Assert.assertEquals(notificationDetailPage.getValueStatus(), "Đặt lịch");
        Assert.assertEquals(notificationDetailPage.getValueTitle(), titleName);
        Assert.assertEquals(notificationDetailPage.getValueNotiType(), type);
//    Assert.assertEquals(notificationDetailPage.getValueContent(),contentName);
        Assert.assertEquals(notificationDetailPage.getValueCreateDate(), createDate);
        Assert.assertEquals(notificationDetailPage.getValueCreator(), creator);
        Assert.assertEquals(notificationDetailPage.getValueSendDate(), sendDate);
//    Assert.assertEquals(notificationDetailPage.getSrcImage(),srcImage);
    }

    @Test(dataProvider = "typeProvider", dataProviderClass = NotificationData.class) // TC_14 (Send Now)
    public void sendNotificationImmediately(String type) {
// Expected: Alert "Notification sent successfully", status Sent.
        notificationManagementPage.clickAddNoti();
        addNotificationPage.clickCancel();
        String urlNotiList = getDriver().getCurrentUrl();
        Assert.assertEquals(notiList, urlNotiList);
        notificationManagementPage.clickAddNoti();
        addNotificationPage.clickNotiTemplate();
        addNotificationPage.clickNotiTypeTemplate(type);
        addNotificationPage.clickNotiTemplate();
        addNotificationPage.setTitle();
        typeName = addNotificationPage.getTextNotiType();
        titleName = addNotificationPage.getTitle();
        contentName = addNotificationPage.getContent();
        srcImage = addNotificationPage.getImage();
        addNotificationPage.clickFile();
        addNotificationPage.clickNotiRecipient("Nhân viên");
        addNotificationPage.recipientChoice(Arrays.asList("kietht5@fpt.com"));
//        staff =addNotificationPage.getStaff();
        addNotificationPage.clickSendNow();
        Assert.assertEquals(notificationManagementPage.getNotiMessage(), "Gửi thông báo thành công");
        String createDate = notificationManagementPage.getCreateDate(titleName);
        String creator = notificationManagementPage.getCreator(titleName);
        String sendDate = notificationManagementPage.getSendDate(titleName);
        notificationManagementPage.clickDetail(titleName);
        Assert.assertEquals(notificationDetailPage.getValueStatus(), "Đã gửi");
        Assert.assertEquals(notificationDetailPage.getValueTitle(), titleName);
        Assert.assertEquals(notificationDetailPage.getValueNotiType(), type);
//        Assert.assertEquals(notificationDetailPage.getValueContent(),contentName);
        Assert.assertEquals(notificationDetailPage.getValueCreateDate(), createDate);
        Assert.assertEquals(notificationDetailPage.getValueCreator(), creator);
        Assert.assertEquals(notificationDetailPage.getValueSendDate(), sendDate);
//        Assert.assertEquals(notificationDetailPage.getSrcImage(),srcImage);
    }

    @Test(dataProvider = "typeProvider", dataProviderClass = NotificationData.class) // TC_15
    public void previewNotification(String type) {
        notificationManagementPage.clickAddNoti();
        addNotificationPage.clickNotiTemplate();
        addNotificationPage.clickNotiTypeTemplate(type);
        addNotificationPage.clickNotiTemplate();
        addNotificationPage.setTitle();
        String title = addNotificationPage.getTitle();
        String contentName = addNotificationPage.getContent();
        String srcImage = addNotificationPage.getImage();
        addNotificationPage.clickAddButton();
        addNotificationPage.clickLink();
        addNotificationPage.randomLink();
        addNotificationPage.clickNotiRecipient("Nhân viên");
        addNotificationPage.recipientChoice(Arrays.asList("kietht5@fpt.com"));
        addNotificationPage.clickFile();
        addNotificationPage.setNameButton();
        Assert.assertTrue(addNotificationPage.checkBtnInPreview());
        Assert.assertEquals(addNotificationPage.getTitlePreview(), title);
        Assert.assertEquals(addNotificationPage.getContentInPreview(), contentName);
        Assert.assertEquals(addNotificationPage.getImageInPreview(), srcImage);
        addNotificationPage.clickSendNow();
        notificationManagementPage.clickDetail(title);
        Assert.assertTrue(addNotificationPage.checkBtnInPreview());
        Assert.assertEquals(addNotificationPage.getTitlePreview(), title);
        Assert.assertEquals(addNotificationPage.getContentInPreview(), contentName);
        Assert.assertTrue(addNotificationPage.imageInPreview());
    }

    @Test(dataProvider = "searchProvider", dataProviderClass = NotificationData.class) // TC_16
    public void searchNotificationList(String text) throws InterruptedException {
        notificationManagementPage.checkSearch(text);
        Assert.assertTrue(notificationManagementPage.verifySearchResultsAllPages(text));
    }

    @Test(dataProvider = "fillStatusProvider", dataProviderClass = NotificationData.class) // TC_17
    public void filterNotificationListByStatus(String[] status) {
        notificationManagementPage.clickSelect();
        notificationManagementPage.clickStatus();
        Assert.assertTrue(notificationManagementPage.verifyStatusChose(Arrays.asList(status)));
        notificationManagementPage.clickStatus();
    }

    @Test // TC_18
    public void displayNotificationTable() {
        Assert.assertTrue(notificationManagementPage.verifyDefaultList());
        notificationManagementPage.clickOptionPage();
        Assert.assertTrue(notificationManagementPage.verifyPagination(100));
    }

    @Test(dependsOnMethods = "scheduleNotificationSuccessfully") // TC_20
    public void editScheduledNotification() {
        notificationManagementPage.clickIconMore(titleName);
        notificationManagementPage.clickEdit();
        addNotificationPage.setTitle();
        addNotificationPage.clickSendNow();
        Assert.assertEquals(notificationManagementPage.getNotiMessage(), "Đã cập nhật thông báo");
    }

    @Test(dependsOnMethods = {"saveDraftNotificationSuccessfully"}) // TC_22
    public void deleteDraftNotification() {
        notificationManagementPage.clickIconMore(draftTitle);
        notificationManagementPage.clickDelete();
        Assert.assertEquals(notificationManagementPage.getTitlePopup(), "Bạn chắc chắn muốn xóa thông báo?");
        Assert.assertEquals(notificationManagementPage.getcontentPopup(), "Xóa thông báo đồng nghĩa người nhận sẽ không thể nhận được thông báo từ bạn. Hành động không thể hoàn tác.");
        notificationManagementPage.clickDeleteInPopup();
        Assert.assertEquals(notificationManagementPage.getNotiMessage(), "Xóa thông báo thành công");
        Assert.assertTrue(notificationManagementPage.checkHide(draftTitle));

    }

    @Test(dependsOnMethods = "sendNotificationImmediately") // TC_24
    public void hideDeleteForSentNotification() {
        notificationManagementPage.clickIconMore(titleName);
        Assert.assertTrue(notificationManagementPage.checkHideBtnDelete());
    }


    @Test(dataProvider = "templateProvider", dataProviderClass = NotificationData.class) // TC_26
    public void useNotificationTemplate(String type, String title, String content) {
        notificationManagementPage.clickAddNoti();
        addNotificationPage.clickNotiTemplate();
        addNotificationPage.clickNotiTypeTemplate(type);
        addNotificationPage.clickNotiTemplate();
        typeName = addNotificationPage.getTextNotiType();
        titleName = addNotificationPage.getTitle();
        Assert.assertEquals(titleName, title);
        titleName = addNotificationPage.setTitle();
        contentName = addNotificationPage.getContent();
        srcImage = addNotificationPage.getImage();
        Assert.assertEquals(typeName, type);
        Assert.assertEquals(contentName, content);
        addNotificationPage.clickFile();
        addNotificationPage.clickNotiRecipient("Nhân viên");
        addNotificationPage.recipientChoice(Arrays.asList("kietht5@fpt.com"));
        staff = addNotificationPage.getStaff();
        addNotificationPage.clickSendNow();
    }

    @Test(dataProvider = "templateProvider", dataProviderClass = NotificationData.class) // TC_27
    public void changeNotificationTemplate(String type, String title, String content) {
        notificationManagementPage.clickAddNoti();
        String titleName = addNotificationPage.setTitle();
        addNotificationPage.clickNotiTemplate();
        addNotificationPage.clickNotiTypeTemplate(type);
        Assert.assertEquals(addNotificationPage.getcontentPopup(), "Các thay đổi hiện tại sẽ không được lưu. Bạn có muốn tiếp tục sử dụng thông báo mẫu?");
        addNotificationPage.clickCancelPopup();
        Assert.assertEquals(addNotificationPage.getTitle(), titleName);
        addNotificationPage.clickNotiTemplate();
        addNotificationPage.clickNotiTemplate();
        addNotificationPage.clickNotiTypeTemplate(type);
        addNotificationPage.clickContinuePopup();
        String titleTemplate = addNotificationPage.getTitle();
        String contentTemplate = addNotificationPage.getContent();
        Assert.assertEquals(addNotificationPage.getTextNotiType(), type);
        Assert.assertEquals(titleTemplate, title);
        Assert.assertEquals(contentTemplate, content);
    }

    @Test() // TC_28
    public void viewNotificationDetailsReceiver() throws InterruptedException {
        notificationManagementPage.clickAddNoti();
        addNotificationPage.clickNotiType();
        addNotificationPage.getRandomNotiType();
        addNotificationPage.setTitle();
        String title = addNotificationPage.getTitle();
        addNotificationPage.setContent("Check content");
        String content = addNotificationPage.getContent();
        addNotificationPage.clickNotiRecipient("Nhân viên");
        addNotificationPage.recipientChoice(Arrays.asList("kietht5@fpt.com"));
        String originalWindow = getDriver().getWindowHandle();
        getDriver().switchTo().newWindow(WindowType.TAB);
        getDriver().navigate().to("https://portal-sop-uat.fpt.vn/trang-chu");
        String newWindow = getDriver().getWindowHandle();
        getDriver().switchTo().window(originalWindow);
        addNotificationPage.clickSendNow();
        getDriver().switchTo().window(newWindow);
        homePage.clickBell();
        homePage.clickNoti(title);
        Assert.assertEquals(title, homePage.getTitlePopup());
        Assert.assertEquals(content, homePage.getcontentPopup());
        homePage.clickClose();
        Assert.assertTrue(homePage.checkHidePopup());
        Thread.sleep(10000);
    }

    @Test(dependsOnMethods = {"useNotificationTemplate"}) // TC_29
    public void cancelCloneNotification() throws InterruptedException {
        notificationManagementPage.clickIconMore(titleName);
        notificationManagementPage.clickCopy();
        Assert.assertEquals(notificationManagementPage.getTitlePopupCopy(), "Bản sao của " + titleName);
        Assert.assertEquals(notificationManagementPage.getMaxLengthTitlePopupCopy(), "150", "Validate sai request");
        notificationManagementPage.clickCreateCopy();
        Thread.sleep(3000);
        Assert.assertEquals(addNotificationPage.getTextNotiType(), typeName);
        Assert.assertEquals(addNotificationPage.getTitle(), "Bản sao của " + titleName);
        Assert.assertEquals(addNotificationPage.getContent(), contentName);
        Assert.assertTrue(addNotificationPage.imageInPreview());
        Assert.assertEquals(addNotificationPage.getStaff(), staff);
        addNotificationPage.clickCancel();
        Assert.assertTrue(notificationManagementPage.checkStatusByTitle("Bản sao của " + titleName));
    }

    @Test(dependsOnMethods = {"scheduleNotificationSuccessfully"}) // TC_31
    public void clonePendingScheduledNotification() {
        notificationManagementPage.clickIconMore(titleName);
        notificationManagementPage.clickCopy();
        notificationManagementPage.clickCreateCopy();
        Assert.assertEquals(addNotificationPage.getDate(), date);
        Assert.assertEquals(addNotificationPage.getTime(), time);
    }
}


