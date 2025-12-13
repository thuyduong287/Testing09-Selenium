package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AdminPage;
import pages.HomePage;
import pages.LoginPage;
import pages.MyInfoPage;
import utils.BaseTest;
import utils.ConfigReader;

import java.util.List;

//import static utils.ExtendReportManager.extent;
import static utils.ExtendReportManager.extentTest;

public class HomeTest extends BaseTest {
    private static final String VALID_USERNAME = ConfigReader.getAdminUsername();
    private static final String VALID_PASSWORD = ConfigReader.getAdminPass();

    @Test
    public void testAccessHomeAfterLogin() throws Exception{
        //B1: Tao oject LoginPage
        extentTest.info("B1: Login vao he thong");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USERNAME, VALID_PASSWORD);

        //B2: Doi trang loading xong
        extentTest.info("B2: Cho 3s sau khi login");
        Thread.sleep(3000);

        //B3: tao object HomePage
        extentTest.info("B3: Khoi tao object HomePage");
        HomePage homePage = new HomePage(driver);

        extentTest.info("Test case 1: Kiem tra Url sau khi login thanh cong");
        String currentUrl = homePage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/dashboard"));

        //Lay list menu trong Homepage
        List<String> actualMenuItems = homePage.getSidebarMenuItems();

        //test them click menu admin
        homePage.clickAdminMenu();
        Thread.sleep(2000);


        //expected menu
        List<String> expectedMenuItems = List.of(
                "Admin",
                "PIM",
                "Leave",
                "Time"
        );

        extentTest.info("Test case 2: Kiem tra menu trong trang Home");
        for(String expectedMenu: expectedMenuItems){
            homePage.highlightMenuByName(expectedMenu, 1000);
            Assert.assertTrue(actualMenuItems.contains(expectedMenu));
        }
    }

    @Test
    //test case: filter admin trong admin page
    public void testSearchAdminInAdminPage() throws Exception{
        //B1: Login
        extentTest.info("B1: Login vao he thong");
        LoginPage loginPage= new LoginPage(driver);
        loginPage.login(VALID_USERNAME, VALID_PASSWORD);
        Thread.sleep(3000);

        //B2: Click vao menu admin
        HomePage homePage = new HomePage(driver);
        extentTest.info("B2: click vao menu admin");
        homePage.clickAdminMenu();
        Thread.sleep(2000);

        //B3: truyen Admin name vao the input trong admin page
        AdminPage adminPage = new AdminPage(driver);
        extentTest.info("B3: truyen admin name vao the input");
        adminPage.enterAdminName();
        Thread.sleep(3000);

        //B4: Click vao user role dropdown
        extentTest.info("B4:Click vao user role dropdown");
        adminPage.clickUserRoleDropdown();

        //B5: Select vào Admin option
        extentTest.info("B5: Select Admin option");
        adminPage.selectAdminRole();

        extentTest.info("B6: click vao status dropdown");
        adminPage.clickStatusDropdown();

        extentTest.info("B7: delect enable option");
        adminPage.selectEnableOption();

        extentTest.info("B8: Click vao search button");
        adminPage.clickSearchBtn();

        //Kiem tra ket qua
        //Strategy 1: so luong dât trong table > 0 => pass
        boolean hasData = adminPage.hasTableData();
        if(hasData){
            extentTest.pass("Co Data");
            Assert.assertTrue(hasData);
        } else {
            extentTest.fail("Khong có data");
            Assert.fail("Khong co data");
        }

        //Strategy 2: kiem tra dung data Admin => pass

        Assert.assertTrue(true);
    }

    @Test
    public void testUploadAvatar() throws Exception{
        //B1: Login
        extentTest.info("B1: Login vao he thong");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USERNAME, VALID_PASSWORD);
        Thread.sleep(1000);

        //B2: Click vao My Info menu o page Home
        extentTest.info("B2: click vao menu My Info");
        HomePage homePage = new HomePage(driver);
        homePage.clickMyInfoMenu();
        Thread.sleep(2000);

        //B3: Click vao avatar
        extentTest.info("B3: Click vao avatar");
        MyInfoPage myInfoPage = new MyInfoPage(driver);
        myInfoPage.clickAvatar();

        //B4: click button upload
        extentTest.info("B4: Click vao upload button");
        myInfoPage.clickpuploadBtn();

        extentTest.info("B5: Upload file testing01.png");
        String uploadImgPath = System.getProperty("user.home") + "/Users/duongltnguyen/Desktop/testing01.png";
        System.out.println("path: " + uploadImgPath);
        myInfoPage.uploadFile(uploadImgPath);

        Assert.assertTrue(true);
    }
}