package com.vtiger.stepsdefinitions;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.codoid.products.exception.FilloException;
import com.codoid.products.fillo.Connection;
import com.codoid.products.fillo.Fillo;
import com.codoid.products.fillo.Recordset;
import com.vtiger.Pages.HomePage;
import com.vtiger.Pages.LeadPage;
import com.vtiger.Pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;

public class basesteps {

    public static Properties prop;
    public static Map<String,Map<String,String>> dt;
    public static WebDriver driver;
    public static LoginPage lp;
    public static HomePage hp;
    public static LeadPage ldp;
    public static String ScenarioName;
    public static ExtentHtmlReporter htmlReporter;
    public static ExtentReports extent;


    public void LaunchApp() throws Exception {
        readsetting();
        //driver=new ChromeDriver();
        readdata();
        System.out.println(dt);
        //System.exit(0);

        if(prop.getProperty("browser").equals("headless"))
        {
            ChromeOptions options=new ChromeOptions();
            options.addArguments("--headless=new");
            driver=new ChromeDriver(options);
        } else if (prop.getProperty("browser").equals("firefox")) {

            driver=new FirefoxDriver();
            
        } else if (prop.getProperty("browser").equals("edge")) {
            driver=new EdgeDriver();
            
        }else
        {
            driver=new ChromeDriver();
        }


        driver.get(prop.getProperty("Appurl"));
        driver.manage().window().maximize();
        int timeout=Integer.parseInt(prop.getProperty("globaltimeout"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));


        lp=new LoginPage(driver);
        hp=new HomePage(driver);
        ldp=new LeadPage(driver);

    }

    public void readsetting() throws Exception {
        prop=new Properties();
        FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/Config/setting.properties");
        prop.load(fis);
    }

    public void readdata() throws FilloException {

        dt=new HashMap<>();

        Fillo fillo=new Fillo();
        Connection connection=fillo.getConnection(System.getProperty("user.dir")+"/src/test/resources/TestData/data.xlsx");
        String strQuery="Select * from Sheet1";
        Recordset recordset=connection.executeQuery(strQuery);
        List<String> ls=recordset.getFieldNames();

        while(recordset.next())
        {
        Map<String,String> m=new HashMap<>();
        for(String colm:ls)
        {
            m.put(colm,recordset.getField(colm));
        }
        dt.put(recordset.getField("Scenario Name"),m);
            //System.out.println(recordset.getField());
        }
        recordset.close();
        connection.close();
    }

    public void createExtentReport()
    {
        Date d=new Date();
        DateFormat ft=new SimpleDateFormat("ddMMyyyyhhmmss");
        String fileName=ft.format(d);
       // htmlReporter= new ExtentHtmlReporter((System.getProperty("user.dir")+"/src/test/java/vtiger/reports/ExtentReport_"+fileName+".html"));

        htmlReporter=new ExtentHtmlReporter(System.getProperty("user.dir")+"/src/test/java/vtiger/reports/ExtentReport_"+fileName+".html");
        //System.getProperty("user.dir")+"/src/test/java/vtiger/reports/ExtentReport_"+fileName+".html"
        extent=  new ExtentReports();
        extent.attachReporter(htmlReporter);
        extent.setSystemInfo("Host Name","Automation Test Hub");
        extent.setSystemInfo("Enviornment","Test");
        extent.setSystemInfo("User Name","Swati");
        htmlReporter.config().setDocumentTitle("Title of the report come here");
        htmlReporter.config().setReportName("Title of the report come here");
        htmlReporter.config().setReportName("Name of the report come here");
        htmlReporter.config().setTheme(Theme.STANDARD);


    }





}
