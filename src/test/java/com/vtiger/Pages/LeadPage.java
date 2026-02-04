package com.vtiger.Pages;

import com.vtiger.utilities.CommonMethods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LeadPage extends CommonMethods {


    private WebDriver driver;

    public LeadPage(WebDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath="//input[@name='lastname']")
    WebElement tb_lastname;

    @FindBy(xpath="//input[@name='firstname']")
    WebElement tb_firstname;

    @FindBy (how= How.XPATH,using="//input[@name='company']")
    WebElement tb_company;

    @FindBy (xpath="//input[@name='button']")
    WebElement btn_save;

    @FindBy (xpath="//td[text()='Last Name:']/following::td[1]")
    WebElement txt_lastname_val;

    @FindBy (xpath="//td[text()='Company:']/following::td[1]")
    WebElement txt_company_val;





    public void createlead(String fname,String lname,String comp)
    {
        setFirstname(fname);
        setLastname(lname);
        setCompany(comp);
        clickSave();
    }

    public void setFirstname(String fname)
    {
//        tb_lastname.clear();
//        tb_lastname.sendKeys(lname);

        setInput(tb_firstname,fname);
    }


    public void setLastname(String lname)
    {
//        tb_lastname.clear();
//        tb_lastname.sendKeys(lname);

        setInput(tb_lastname,lname);
    }
    public void setCompany(String comp)
    {
//        tb_company.clear();
//        tb_company.sendKeys(comp);
        setInput(tb_company,comp);

    }
    public void clickSave()
    {
       // btn_save.click();
        clickElement(btn_save);
    }
    public void verifyLastNameText(String lname)
    {
        //txt_lastname_val.getText().equals(lname);
        verifyGetText(txt_lastname_val,lname);
    }
    public void verifyCompanyText(String comp)
    {
        //txt_company_val.getText().equals(comp);
        verifyGetText(txt_company_val,comp);
    }





}
