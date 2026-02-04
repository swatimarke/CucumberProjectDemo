package com.vtiger.Pages;

import com.vtiger.utilities.CommonMethods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends CommonMethods
{
private WebDriver driver;

public LoginPage(WebDriver driver)
{
    super(driver);
    this.driver=driver;
    PageFactory.initElements(driver,this);
}

//different ways to initialize the webelements
/*String tb_username="user_name";
String tb_password="user_password";
String btn_login="Login";


By tb_username= By.name("user_name");
By tb_password=By.name("user_password");
By btn_login=By.name("Login");

*/

 @FindBy (xpath="//input[@name='user_name']")
    WebElement tb_userid;

    @FindBy (how= How.XPATH,using="//input[@name='user_password']")
    WebElement tb_pwd;

    @FindBy (xpath="//input[@name='Login']")
    WebElement btn_login;

    @FindBy (xpath="//img[@src='include/images/vtiger-crm.gif']")
    WebElement img_logo;

    @FindBy (xpath="//td[contains(text(),' You must specify a valid username and password. ')]")
    WebElement msg_error;


    public void login(String uid,String pwd)
    {
    setusername(uid);
    setpassword(pwd);
    clickLogin();

    }


    public void setusername(String uid)
    {
//        tb_userid.clear();
//        tb_userid.sendKeys(uid);

        setInput(tb_userid,uid);
    }
    public void setpassword(String pwd)
    {
//        tb_pwd.clear();
//        tb_pwd.sendKeys(pwd);
        setInput(tb_pwd,pwd);


    }
    public void clickLogin()
    {
//    btn_login.click();
        clickElement(btn_login);
    }
    public void verifyUserName()
    {
       // tb_userid.isDisplayed();
        ElementDisplay(tb_userid);
    }

    public void verifyLogo()
    {
       // img_logo.isDisplayed();
        ElementDisplay(img_logo);
    }
    public void verifyErrorMsg()
    {
       // msg_error.isDisplayed();
        ElementDisplay(msg_error);
    }

















}
