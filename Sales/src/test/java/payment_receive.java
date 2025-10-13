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

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class payment_receive {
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
        public void newItem() {
            driver.get(baseURL.admin + "/payment_receives");
            List<WebElement> newpayment= driver.findElements(By.className("btn-info"));
            newpayment.get(0).click();
            List <WebElement> customer = driver.findElements(By.className("filter-option-inner-inner"));
            customer.get(0).click();
            //search
            List <WebElement> search = driver.findElements(By.className("form-control"));
            search.get(2).sendKeys("0");
            driver.findElement(By.id("bs-select-10-1")).click();
            driver.findElement(By.id("amount")).sendKeys("30000");
            List <WebElement> deposit = driver.findElements(By.className("filter-option-inner-inner"));
            deposit.get(1).click();
            List <WebElement> search1 = driver.findElements(By.className("form-control"));
            search1.get(8).sendKeys("d");
            driver.findElement(By.id("bs-select-1-3")).click();
            List <WebElement> method = driver.findElements(By.className("filter-option-inner-inner"));
            method.get(4).click();
            //List <WebElement> search2 = driver.findElements(By.className("form-control"));
            //search2.get(11).sendKeys("d");
            driver.findElement(By.id("bs-select-3-1")).click();
            List <WebElement> received = driver.findElements(By.className("filter-option-inner-inner"));
            received.get(5).click();
            driver.findElement(By.id("bs-select-4-1")).click();
            driver.findElement(By.id("cheque_no")).sendKeys("0912383893");
            List <WebElement> bank= driver.findElements(By.className("filter-option-inner-inner"));
            bank.get(7).click();
            driver.findElement(By.id("bs-select-6-1")).click();

            WebElement button = driver.findElement(By.id("payment_receive_submit_btn"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);
            button.click();



        }


}
