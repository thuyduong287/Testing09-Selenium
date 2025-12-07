package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.time.Duration;

import static utils.ExtendReportManager.extentTest;

public class BaseTest {
    protected WebDriver driver;

    //Ham khoi tao extent report truoc khi chay tat ca test
    @BeforeSuite
    public void setUpSuite(){
        ExtendReportManager.getInstance();
    }

    @AfterSuite
    public void tearDownSuite(){
        ExtendReportManager.flushReport();
    }

    //Hàm khởi tạo môi trường test
    @BeforeMethod
    public void setup(ITestResult result) {
        //Tao test case trong report
        String testName = result.getMethod().getMethodName();
        String testDescription = result.getMethod().getDescription();
        if (testDescription != null || testDescription.isEmpty()){
            testDescription = "test case" + testName;
        }
        extentTest = ExtendReportManager.createTest(testName, testDescription);

//        B1: cấu hình ChromeDriver
        WebDriverManager.chromedriver().setup();

//        B2: cấu hình các tùy chọn
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

//        B3: khởi tạo ChromeDriver
        driver = new ChromeDriver(options);

//        B4: Doi khoang 10s
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }


    @AfterMethod
    public void tearDown(ITestResult result) {
        //Kiem tra ket qua va log vao report
        if(result.getStatus() == ITestResult.SUCCESS){
            extentTest.pass("Test Case passed: " + result.getMethod().getMethodName());
        }

        if(result.getStatus() == ITestResult.FAILURE){
            extentTest.fail("Test case Failed: " + result.getMethod().getMethodName());
            if(result.getThrowable() != null){
                extentTest.fail(result.getThrowable());
            }
        }

        if(driver != null) {
            driver.quit();
        }
    }
}
