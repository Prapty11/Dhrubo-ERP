import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class proposal {
    WebDriver driver;
    //String baseURL = "https://demo.clouderppro.com/admin";
    @BeforeAll
    public  void setup() throws InterruptedException {
        driver = new ChromeDriver();
        driver.get(baseURL.admin);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        Thread.sleep(5000);
    }

    @Test
    public void login() throws InterruptedException {
        driver.get(baseURL.admin + "/authentication");
        driver.findElement(By.id("email")).sendKeys("demo@dhrubonetworks.com");
        driver.findElement(By.id("password")).sendKeys("admin123@dhrubonetworks.com");

        WebElement btn = driver.findElement(By.tagName("button"));
        Actions action = new Actions(driver);
        action.click(btn).perform();

        Thread.sleep(5000);
    }
    @Test
    public void proposal(){
        driver.get(baseURL.admin + "/proposals/proposal");
        List <WebElement> newproposal = driver.findElements(By.className("btn-info"));
        newproposal.get(0).click();
        driver.findElement(By.id("subject")).sendKeys("wifi line");



    }
}
