package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

public class MyInfoPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;

    //locator cho flow upload avatar
    //orangehrm-edit-employee-image-wrapper
    private final By avatarWrapper = By.cssSelector(".orangehrm-edit-employee-image-wrapper");

    //button.employee-image-action
    private final By uploadBtn = By.cssSelector("button.employee-image-action");

    //input file (element ẩn) -> input[type='file']
    private final By fileInput = By.cssSelector("input[type='file']");

    private static int stepCount = 0;
    private static String screenshotDir;

    public MyInfoPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.js = (JavascriptExecutor) driver;

        // setup take screenshot
        //  reset step count va tao thu muc screenshot moi cho tung test case
        stepCount = 0;
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        //tao duong dan folder de luu screenshot
        screenshotDir = System.getProperty("user.dir") + "/test-output/screenshots/MyInfoPage" + timestamp;

        // tao folder dua tren screenshotDir
        new File(screenshotDir).mkdirs();
    }

    //    ham highlight
    public WebElement highlightElement(WebElement element) throws Exception {
        js.executeScript(
                "arguments[0].style.border='3px solid red';" +
                        "arguments[0].style.backgroundColor='yellow';" +
                        "arguments[0].style.boxShadow='0 0 10px red';",
                element
        );
        Thread.sleep(500);
        return element;
    }

    //    ham remove highlight
    public void removeHighlight(WebElement element) {
        js.executeScript(
                "arguments[0].removeAttribute('style');",
                element
        );
    }

    //    captureScreenShot
    public  void captureHighlight(WebElement element, String stepName) throws Exception {
        highlightElement(element);
//        chup man hinh
        File fileName = new File(screenshotDir + "/Step_" + stepCount++ + stepName + ".png");
        ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE).renameTo(fileName);

        removeHighlight(element);
    }

    //B1: Click avatar
    public void clickAvatar() throws Exception{
        // Backup truong hop uploadBtn chua xuat hien
        wait.until(ExpectedConditions.elementToBeClickable(uploadBtn));
        WebElement avatar = driver.findElement(avatarWrapper);
        captureHighlight(avatar, "_Click_Avatar");
        avatar.click();
        Thread.sleep(2000);
    }

    //B2: click button upload
    public void clickpuploadBtn() throws Exception{
        // Backup truong hop uploadBtn chua xuat hien
        wait.until(ExpectedConditions.elementToBeClickable(uploadBtn));
        WebElement uploadButton = driver.findElement(uploadBtn);
        captureHighlight(uploadButton, "_Click_UploadBtn");
        uploadButton.click();
        Thread.sleep(2000);
    }

    public void uploadFile (String filePath) throws Exception{
        wait.until(ExpectedConditions.presenceOfElementLocated(fileInput));
        Thread.sleep(1000);

        //Tim input file
        WebElement inputFileElemnet = driver.findElement(fileInput);
        js.executeScript(
                "argument[0].style.display='block';" +
                        "argument[0].style.visibility='visible';",
                inputFileElemnet
        );
        Thread.sleep(500);
        captureHighlight(inputFileElemnet, "_Upload_File");

        inputFileElemnet.sendKeys(filePath);
        Thread.sleep(3000);

        //Capture man hinh sau khi upload thanh cong avatar
        File afterUpload = new File(screenshotDir + "/Step_" + ++stepCount + "_After_upload.png");
        ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).renameTo(afterUpload);
    }
}
