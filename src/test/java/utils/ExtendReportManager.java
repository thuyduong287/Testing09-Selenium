package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtendReportManager {
    //attribute giup tao file HTML report
    private static ExtentReports extent;

    //Attribut tuong tac truc tiep voi test va render
    //infor test case thong qua extent
    public static ExtentTest extentTest;

    //Ham khoi tao
    public static ExtentReports getInstance() {
        if (extent == null) {
            //Tao ten file voi format timestamp
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            String reportPath = System.getProperty("user.dir") + "/" + ConfigReader.getReportPath() + "/Report" + timestamp +".html";

            //Tao ExtentSparkReporter
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

            //Cau hinh report: title, report name, them, ngay tao report,...
            sparkReporter.config().setDocumentTitle("Orange HRM test");
            sparkReporter.config().setReportName("Selenium test execution");
            sparkReporter.config().setTheme(Theme.DARK);
            sparkReporter.config().setTimeStampFormat("yyyy-MM-dd");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
        }
        return extent;
    }

    //Ham tao test case moi
    public static ExtentTest createTest(String testName, String description){
        extentTest = getInstance().createTest(testName, description);
        return extentTest;
    }

    public static ExtentTest getTest(){
        return extentTest;
    }

    //Ham flush de ghi info testcase ra file
    public static void flushReport(){
        if(extent != null){
            extent.flush();
        }
    }
}
