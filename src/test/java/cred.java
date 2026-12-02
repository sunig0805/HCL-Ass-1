
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
public class cred {

        public static void main(String[] args) {
            WebDriver driver;
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
            driver.get("https://www.github.com/login");
            driver.findElement(By.id("login_field")).sendKeys("sunig005");
            driver.findElement(By.id("password")).sendKeys("sunig005");
            driver.findElement(By.name("commit")).submit();


        }

}
