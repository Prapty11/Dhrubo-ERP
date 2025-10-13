import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.List;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class items {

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
        driver.get(baseURL.admin + "/invoice_items");
        List<WebElement> newproposal= driver.findElements(By.className("btn-info"));
        newproposal.get(1).click();
        //items
        driver.findElement(By.id("description")).sendKeys("Photoshop");
        //category
        List <WebElement> category = driver.findElements(By.className("filter-option-inner-inner"));
        category.get(0).click();
        driver.findElement(By.id("bs-select-1-1")).click();
        driver.findElement(By.id("rate")).sendKeys("100");
        //unit
        List <WebElement> unit = driver.findElements(By.className("filter-option-inner-inner"));
        unit.get(1).click();
        driver.findElement(By.id("bs-select-2-2")).click();
        //Product Manager
        List <WebElement> manager = driver.findElements(By.className("filter-option-inner-inner"));
        manager.get(2).click();
        driver.findElement(By.id("bs-select-3-1")).click();
        //Billing Cycle
        List <WebElement> cycle = driver.findElements(By.className("filter-option-inner-inner"));
        cycle.get(3).click();
        driver.findElement(By.id("bs-select-4-0")).click();
        //Type
        List <WebElement> type = driver.findElements(By.className("filter-option-inner-inner"));
        type.get(4).click();
        driver.findElement(By.id("bs-select-5-0")).click();
        //Inventory
        List <WebElement> inventory = driver.findElements(By.className("filter-option-inner-inner"));
        inventory.get(5).click();
        driver.findElement(By.id("bs-select-6-2")).click();
        //order
        driver.findElement(By.id("order")).sendKeys("1");
        //description
        List <WebElement> order = driver.findElements(By.className("filter-option-inner-inner"));
        order.get(6).click();
        driver.findElement(By.id("bs-select-7-1")).click();
        driver.findElement(By.id("long_description")).sendKeys("Cloudy rivers wander softly beneath glowing lanterns, whispers echo through timeless valleys, distant horizons shimmer brightly, forgotten melodies awaken dreams, silent stars cradle hope, gentle winds weave secrets across endless paths.");
        //Button
            List <WebElement> save = driver.findElements(By.tagName("button"));
            save.get(20).click();
           Thread.sleep(3000);



    }
}
