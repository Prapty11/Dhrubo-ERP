import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;
import java.util.Random;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class Leads {
    WebDriver driver;
    //String baseURL = "https://demo.clouderppro.com/admin";
    @BeforeAll
    public void setup() throws InterruptedException {
        driver = new ChromeDriver();
        driver.get(baseURL.admin_URL);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        Thread.sleep(5000);
    }
    @Test
    public void login() throws InterruptedException {
        driver.get(baseURL.admin_URL+ "/authentication");
        driver.findElement(By.id("email")).sendKeys("demo@dhrubonetworks.com");
        driver.findElement(By.id("password")).sendKeys("admin123@dhrubonetworks.com");

        WebElement btn = driver.findElement(By.tagName("button"));
        Actions action = new Actions(driver);
        action.click(btn).perform();

        Thread.sleep(5000);
    }
   @Test
    public void newLead(){
      driver.get(baseURL.admin_URL + "/leads");
      List <WebElement> newlead=driver.findElements(By.className("btn-info"));
      newlead.get(0).click();


       Random rand= new Random();
       int randomNUM = rand.nextInt(10000);

       String randomName = "User" + randomNUM;
       String randomCompany= "Company" + randomNUM;
       String randomEmail = "user" + randomNUM + "@testmail.com";
       String randomPhone = "017" + (1000000 + rand.nextInt(9000000));


        driver.findElement(By.id("company")).sendKeys(randomCompany);
       List <WebElement> contractname= driver.findElements(By.id("name"));
       contractname.get(1).sendKeys(randomName);

       driver.findElement(By.id("title")).sendKeys("SQA");
       List <WebElement> contactname = driver.findElements(By.id("name"));
       contactname.get(1).click();
       driver.findElement(By.id("email")).sendKeys(randomEmail);
       driver.findElement(By.id("phonenumber")).sendKeys(randomPhone);

       //Lead Type
       List <WebElement> leadtype = driver.findElements(By.className("filter-option"));
       leadtype.get(13).click();
       List<WebElement> regular = driver.findElements(By.className("text"));
       regular.get(1).click();

       //Lead Payment
       List <WebElement> leadpayment = driver.findElements(By.className("filter-option"));
       leadpayment.get(15).click();
       List <WebElement> paymenttype = driver.findElements(By.className("text"));
       paymenttype.get(6).click();

       JavascriptExecutor js = (JavascriptExecutor) driver;
       js.executeScript("window.scrollBy(0,0)");  // 500px উপরে উঠবে

       //source
       List <WebElement> source = driver.findElements(By.className("filter-option-inner-inner"));
       source.get(8).click();
       List <WebElement> dropdown = driver.findElements(By.className("text"));
       dropdown.get(2).click();

       //status
       List <WebElement> status = driver.findElements(By.className("filter-option"));
       status.get(7).click();
       List <WebElement> dropdown2 = driver.findElements(By.className("text"));
       dropdown2.get(1).click();

       // Save Button
       WebElement save = driver.findElement(By.id("lead-form-submit"));
       Actions actions = new Actions(driver);
       actions.click(save).perform();

       List <WebElement> contracts = driver.findElements(By.className("active"));
       contracts.get(3).click();
       driver.findElement(By.id("lead_add_contact_btn")).click();

    }



}








