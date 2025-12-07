package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ConfigReader;

public class LoginPage {
    //define attribute
    //Selenium => WebDriver
    private WebDriver driver;

    //define các element trong Login page
    //Form username
    private By usernameField = By.name("username");
    //form password
    private By passwordField = By.name("password");
    //button login
    private By loginButton = By.xpath("//button[@type='submit' or text()='Login']");
    //error message có trên web
    private By errorMessage = By.xpath("//div[@role='alert']");
    //endpoint của page login
    private final String loginUrl = ConfigReader.getLoginURL();

    //Hàm khởi tạo có tham số
    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    //Hàm mở trang login
    public void openLoginPage(){
        driver.get(loginUrl);
    }

    //hàm nhập username vào form input
    public void enterUsername (String username){
        //B1: tìm element input username trên web
        WebElement usernameElement = driver.findElement(usernameField);
        //B2: Xóa dữ liệu cũ trên form input nếu có
        usernameElement.clear();
        //B3: Nhập username vào form input
        usernameElement.sendKeys(username);
    }

    //hàm nhập password vào form input
    public void enterPassword (String password){
        //B1: tìm element input username trên web
        WebElement passwordElement = driver.findElement(passwordField);
        //B2: Xóa dữ liệu cũ trên form input nếu có
        passwordElement.clear();
        //B3: Nhập username vào form input
        passwordElement.sendKeys(password);
    }

    //Hàm click button Login
    public void clickLoginButton(){
        WebElement loginButtonElement = driver.findElement(loginButton);
        loginButtonElement.click();
    }

    //Hàm login để tổng hợp các buoc login
    public void login(String username, String password){
        openLoginPage();
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    //Hàm kiểm tra có lỗi hay không
    public boolean isErrorDisplayed(){
        try {
            WebElement errorElement =driver.findElement(errorMessage);

            return errorElement.isDisplayed();
        } catch (Exception e){
            //Vào catch khi ko thấy element
            return false;
        }
    }

    //Hàm get endpointUrl
    public String getCurrentUrl(){
        return driver.getCurrentUrl();
    }
}
