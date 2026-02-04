package com.vtiger.stepsdefinitions;

import com.vtiger.Pages.LoginPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class login_steps extends basesteps{

    @Before
    public void getScenario(Scenario scenario)
    {
      ScenarioName =scenario.getName();

    }
    @After
    public void teardown()
    {
        if (driver!=null)
        {
            driver.quit();
        }

    }

    @Given("User should be on login page")
    public void user_should_be_on_login_page() throws Exception {


//        driver=new ChromeDriver();
//        driver.get("http://localhost:100");
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        LaunchApp();
    }
    @When("User enters valid credentials and click on login")
    public void user_enters_valid_credentials_and_click_on_login() {
        // Write code here that turns the phrase above into concrete actions
//    driver.findElement(By.name("user_name")).sendKeys("admin");
//    driver.findElement(By.name("user_password")).sendKeys("admin");
//    driver.findElement(By.name("Login")).click();

        //lp.login("admin","admin");
        lp.login(dt.get(ScenarioName).get("Userid"),dt.get(ScenarioName).get("Password"));


    }
    @Then("User should be navigated to home page")
    public void user_should_be_navigated_to_home_page() {
       // driver.findElement(By.linkText("Home")).isDisplayed();
        hp.verifyhome();

    }
    @Then("User can verify the logout link")
    public void user_can_verify_the_logout_link() {
       // driver.findElement(By.linkText("Logout")).isDisplayed();
        hp.verifyLogout();


    }

    @When("User enters invalid credentials and click on login")
    public void user_enters_Invalid_credentials_and_click_on_login(String uid,String pwd) {
        // Write code here that turns the phrase above into concrete actions
//        driver.findElement(By.name("user_name")).sendKeys("admin123");
//        driver.findElement(By.name("user_password")).sendKeys("admin");
//        driver.findElement(By.name("Login")).click();


      //lp.login(uid,pwd);
      lp.login(dt.get(ScenarioName).get("Userid"),dt.get(ScenarioName).get("Password"));



    }
    @Then("User should be navigated to login page")
    public void user_should_be_navigated_to_login_page() {
        //driver.findElement(By.name("user_name")).isDisplayed();

 lp.verifyUserName();

    }
    @Then("User can verify the error message")
    public void user_can_verify_the_error_message() {
      //driver.findElement(By.xpath("//*[contains(text(),'You must specify a valid username and password.')]"));
        lp.verifyErrorMsg();

    }

    @When("User enters invalid credentials as username {string} and password {string}")
    public void user_enters_invalid_credentials_as_username_and_password(String uid, String pwd) {
        // Write code here that turns the phrase above into concrete actions
//        driver.findElement(By.name("user_name")).sendKeys(uid);
//        driver.findElement(By.name("user_password")).sendKeys(pwd);
//        driver.findElement(By.name("Login")).click();

      //  lp.login("admin133","admin");
        lp.login(dt.get(ScenarioName).get("Userid"),dt.get(ScenarioName).get("Password"));

}




}
