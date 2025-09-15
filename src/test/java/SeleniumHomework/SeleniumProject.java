package SeleniumHomework;

import io.qameta.allure.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SeleniumProject {

   // @Owner("Saumitra");
    //@Description("Selenium Minimum Project");
    @Test
    public void startatrial(){
        WebDriver driver=new ChromeDriver();
        //didriver.open("https://app.vwo.com/#/login");
        driver.get("https://app.vwo.com/#/login");
        driver.manage().window().maximize();
        WebElement partial_match = driver.findElement(By.partialLinkText("Start a free trial"));
        partial_match.click();
        //WebElement businessemail = driver.findElement(By.name("Business Email "));
        WebElement email = driver.findElement(By.id("page-v1-step1-email"));
        email.sendKeys("abc");
        WebElement checkbox = driver.findElement(By.name("gdpr_consent_checkbox"));
        checkbox.click();
        WebElement button = driver.findElement(By.tagName("button"));
        button.click();
        //WebElement error_mssg = driver.findElement(By.className("invalid-reason"));
        WebElement error_mssg = driver.findElement(By.cssSelector(".invalid-reason"));
        Assert.assertEquals(error_mssg.getText(),"The email address you entered is incorrect.");
        driver.close();

    }
}
