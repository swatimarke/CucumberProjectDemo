package com.vtiger.Pages;

import com.vtiger.utilities.CommonMethods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends CommonMethods {


    private WebDriver driver;

    public HomePage(WebDriver driver)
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

    @FindBy(linkText="Logout")
    WebElement lnk_logout;

    @FindBy (linkText = "New Lead")
    WebElement lnk_newlead;

    @FindBy(linkText = "Home")
    WebElement lnk_home;




    public void clickNewLead()
    {
        //lnk_newlead.click();
        clickElement(lnk_newlead);
    }

    public void clickLogout()
    {
        //lnk_logout.click();
        clickElement(lnk_logout);
    }
    public void verifyLogout()
    {
        //lnk_logout.isDisplayed();
        ElementDisplay(lnk_logout);
    }

    public void verifyhome()
    {
        //lnk_home.isDisplayed();
        ElementDisplay(lnk_home);
    }



}
