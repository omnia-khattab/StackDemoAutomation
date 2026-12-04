package baseTests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import pages.ProductPage;
import pages.SignInPage;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected ProductPage productPage;
    protected SignInPage signInPage;
    @BeforeClass
    public void setup(){
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        productPage = new ProductPage(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    @BeforeMethod
    public void goToProductPage(){
        driver.get("https://bstackdemo.com/");
        Assert.assertEquals(driver.getTitle(),"StackDemo","The Title of the product page is not correct");
        Assert.assertEquals(driver.getCurrentUrl(),"https://bstackdemo.com/","The URL is not correct");
    }
    // Logs out after each test so the next test starts logged out (the browser is shared in the class)
    @AfterMethod(alwaysRun = true)
    public void logoutIfLoggedIn() {
        if (productPage.isUserLoggedIn()) {
            productPage.clickLogout();
        }
    }

    @AfterClass
    public void tearDown(){
        driver.quit();
    }
}
