package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;

public class AdminPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;
    //    tim element
//    test case filter user tren admin page
//    b1: truyen admin vao input
//    <input data-v-1f99f73c="" class="oxd-input oxd-input--active">
//    //input[@class='oxd-input oxd-input--active']
    private final By userInput = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");

    //    <div data-v-67d2aedf="" data-v-13cf171c="" class="oxd-select-text oxd-select-text--active">
//        <div data-v-67d2aedf="" class="oxd-select-text-input" tabindex="0">-- Select --
//        </div>
//        <div data-v-67d2aedf="" class="oxd-select-text--after">
//            <i data-v-bddebfba="" data-v-67d2aedf="" class="oxd-icon bi-caret-down-fill oxd-select-text--arrow"></i>
//        </div>
//    </div>
//    //div[@class='oxd-select-text oxd-select-text--active']
    private final By userRoleDropdown = By.xpath("(//div[@class='oxd-select-text oxd-select-text--active'])[1]");

    //    <div data-v-40acfd38="" data-v-13cf171c="" role="listbox" class="oxd-select-dropdown --positon-bottom" loading="false">
//        <div data-v-d130bb63="" data-v-13cf171c="" role="option" class="oxd-select-option">-- Select --
//        </div>
//        <div data-v-d130bb63="" data-v-13cf171c="" role="option" class="oxd-select-option --focused">
//            <span data-v-13cf171c="">Admin</span>
//        </div>
//        <div data-v-d130bb63="" data-v-13cf171c="" role="option" class="oxd-select-option">
//            <span data-v-13cf171c="">ESS</span>
//        </div>
//    </div>
//    //div[@role='option']
    private final By adminRoleOption = By.xpath("(//div[@role='option'])[2]");

    private final By statusDropdown = By.xpath("(//div[@class='oxd-select-text oxd-select-text--active'])[2]");
    private final By enableOption = By.xpath("(//div[@role='option'])[2]");
//    <div data-v-40acfd38="" data-v-13cf171c="" role="listbox" class="oxd-select-dropdown --positon-bottom" loading="false">
//        <div data-v-d130bb63="" data-v-13cf171c="" role="option" class="oxd-select-option">-- Select --
//        </div>
//        <div data-v-d130bb63="" data-v-13cf171c="" role="option" class="oxd-select-option">
//            <span data-v-13cf171c="">Enabled</span>
//        </div>
//        <div data-v-d130bb63="" data-v-13cf171c="" role="option" class="oxd-select-option">
//            <span data-v-13cf171c="">Disabled</span>
//        </div>
//    </div>

    private final By searchBtn = By.xpath("//button[@type='submit']");
    private final By dataRows = By.xpath("//div[@class='oxd-table-card']");
    private static int stepCount = 0;
    private static String screenshotDir;

    public AdminPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.js = (JavascriptExecutor) driver;

//        setup take screenshot
//        reset step count va tao thu muc screenshot moi cho tung test case
        stepCount = 0;
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
//        tao duong dan folder de luu screenshot
        screenshotDir = System.getProperty("user.dir") + "/test-output/screenshots/AdminPage_" + timestamp;

//        tao folder dua tren screenshotDir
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

    //    B1: enter admin name vao input
    public void enterAdminName() throws Exception {
        WebElement input = driver.findElement(userInput);
        captureHighlight(input, "Enter_Admin_Name");
        input.sendKeys("Admin");
    }

    //    B2: click vao dropdown user role
    public void clickUserRoleDropdown() throws Exception {
        WebElement dropdown = driver.findElement(userRoleDropdown);
        captureHighlight(dropdown, "Click_UserRole_Dropdown");
        dropdown.click();
        Thread.sleep(2000);
    }

    //    B3: click vao option Admin
    public void selectAdminRole() throws Exception{
        WebElement AdminRoleOption = driver.findElement(adminRoleOption);
        captureHighlight(AdminRoleOption, "Select_Admin_Role");
        AdminRoleOption.click();
        Thread.sleep(2000);
    }

    //    B4: select enableSelect
    public void clickStatusDropdown() throws Exception {
        WebElement dropdown = driver.findElement(statusDropdown);
        captureHighlight(dropdown,"Click_Status_Dropdown");
        dropdown.click();
        Thread.sleep(2000);
    }

    public void selectEnableOption() throws Exception {
        WebElement option = driver.findElement(enableOption);
        captureHighlight(option,"Select_Enable_Option");
        option.click();
        Thread.sleep(2000);
    }

    public void clickSearchBtn() throws Exception {
        WebElement searchButton = driver.findElement(searchBtn);
        captureHighlight(searchButton, "Click_Search_Btn");

//        js.executeScript(
//                "arguments[0].style.border = '3px solid red';"+
//                        "arguments[0].style.backgroundColor='yellow';",
//                searchButton
//        );
        Thread.sleep(2000);
        searchButton.click();
        Thread.sleep(2000);
    }

    //    ham kiem tra
    public boolean hasTableData() {
        List<WebElement> rows = driver.findElements(dataRows);
        return rows.size() > 0;
    }
}