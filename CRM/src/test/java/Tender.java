import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.List;
import java.util.Random;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class Tender {
    WebDriver driver;
    //String baseURL = "https://demo.clouderppro.com/admin";
    @BeforeAll
    public void setup() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        Thread.sleep(5000);
    }

    @Test
    public void login() throws InterruptedException {
        driver.get(baseURL.admin_URL + "/authentication");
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
        List<WebElement> newlead=driver.findElements(By.className("btn-info"));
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
        driver.findElement(By.id("email")).sendKeys(randomEmail);
        driver.findElement(By.id("phonenumber")).sendKeys(randomPhone);

        //Lead Type
        List <WebElement> leadtype = driver.findElements(By.className("filter-option"));
        leadtype.get(13).click();
        List<WebElement> tender = driver.findElements(By.className("text"));
        tender.get(2).click(); //Tender

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,0)");

        List <WebElement> tendertype = driver.findElements(By.className("filter-option"));
        tendertype.get(14).click();
        List<WebElement> OTM = driver.findElements(By.className("text"));
        OTM.get(5).click();

        List <WebElement> reference = driver.findElements(By.tagName("input"));
        reference.get(57).sendKeys("newrefer");


        //Tender name
        List <WebElement> name = driver.findElements(By.tagName("input"));
        name.get(56).sendKeys("new tender");

        //Tender Doc Price
        //List <WebElement> price = driver.findElements(By.tagName("input"));
       // price.get(54).sendKeys(randomPhone);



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







    }
}
