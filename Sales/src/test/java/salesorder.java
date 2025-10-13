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
public class salesorder {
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
    public void newItem() throws InterruptedException {
        driver.get(baseURL.admin + "/estimates");
        List<WebElement> newSalesOrder= driver.findElements(By.className("btn-info"));
        newSalesOrder.get(0).click();
        //customer
        List <WebElement> customer =driver.findElements(By.className("filter-option-inner-inner"));
        customer.get(0).click();
        List <WebElement> search =driver.findElements(By.className("form-control"));
        search.get(1).sendKeys("p");
        driver.findElement(By.id("bs-select-16-1")).click();
        //Project
        List <WebElement> project =driver.findElements(By.className("filter-option-inner-inner"));
        project.get(1).click();
        List <WebElement> search1 =driver.findElements(By.className("form-control"));
        search1.get(2).sendKeys("I");
        driver.findElement(By.id("bs-select-20-0")).click();

        List <WebElement> agent =driver.findElements(By.className("filter-option-inner-inner"));
        agent.get(6).click();
        //List <WebElement> search2 =driver.findElements(By.className("form-control"));
        //search2.get(19).sendKeys("is");
        driver.findElement(By.id("bs-select-5-4")).click();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
        //table
        WebElement cell = driver.findElement(By.xpath("//*[@id=\"proposal_items\"]/div[1]/div/div/div/table/tbody/tr/td[2]"));
        Actions actions = new Actions(driver);
        actions.doubleClick(cell).perform();

    }
}
