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

import javax.print.DocFlavor;
import java.time.Duration;
import java.util.List;
import java.util.Random;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)

public class staffcreation {
    WebDriver driver;
    //String baseURL = "https://demo.clouderppro.com/admin";
    @BeforeAll
    public void setup() throws InterruptedException {

        driver = new ChromeDriver();
        driver.get(baseURL.admin_url);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        Thread.sleep(5000);
    }

    @Test
      public void login() throws InterruptedException {
        //driver.get(baseURL + "/authentication");
        driver.findElement(By.id("email")).sendKeys("demo@dhrubonetworks.com");
        driver.findElement(By.id("password")).sendKeys("admin123@dhrubonetworks.com");

        WebElement btn = driver.findElement(By.tagName("button"));
        Actions action = new Actions(driver);
        action.click(btn).perform();

       Thread.sleep(5000);
    }

    @Test
    public void formfillup() throws InterruptedException {
        driver.get(baseURL.admin_url + "/hr_profile/new_member");
        Random rand= new Random();
        int randomNUM = rand.nextInt(10000);

        String randomName = "User" + randomNUM;
        String randomCode = "00" + (1000 + rand.nextInt(9000));
        String randomEmail = "user" + randomNUM + "@testmail.com";
        String randomPhone = "017" + (1000000 + rand.nextInt(9000000));

        WebElement firstname =driver.findElement(By.id("firstname"));
        firstname.sendKeys(randomName);

        WebElement Staffcode =driver.findElement(By.id("staff_identifi"));
        Staffcode.sendKeys(randomCode);

       WebElement fathername= driver.findElement(By.id("father_name"));
       fathername.sendKeys(randomName);

        WebElement mothername= driver.findElement(By.id("mother_name"));
        mothername.sendKeys(randomName);

        WebElement officeMail= driver.findElement(By.id("email"));
        officeMail.sendKeys(randomEmail);

        WebElement officeNumber = driver.findElement(By.id("officenumber"));
        officeNumber.sendKeys(randomPhone);

        WebElement jobposition =  driver.findElement(By.id("job_position"));
        Select select = new Select(jobposition);
        select.selectByVisibleText("SQA Engineer");

        WebElement element = driver.findElement(By.id("dep_13"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        Thread.sleep(1000);; // optional small wait
        element.click();

        List<WebElement> saveButton = driver.findElements(By.tagName("button"));
        //Actions action = new Actions(driver);
        saveButton.get(17).click();

    }
}
