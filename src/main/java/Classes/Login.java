package Classes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;



public class Login {

    WebDriver driver;

    @Test

    public void login() throws InterruptedException {


        driver = new ChromeDriver();

        driver.get("https://ndosisimplifiedautomation.vercel.app/");
        driver.manage().window().maximize();
//*[@id="app-root"]/nav/div[1]/div[3]/button
        //*[@id="app-root"]/nav/div[1]/div[2]/button[2]/span[2]

        //*[@id="login-email"]

        // Find the login button using XPath
        WebElement loginButton = driver.findElement(By.xpath("//*[@id='app-root']/nav/div[1]/div[3]/button"));

        // Click the login button
        loginButton.click();

       WebElement Username = driver.findElement(By.xpath("//*[@id=\"login-email\"]"));

       Username.sendKeys("phila@ndosi.com");

       WebElement Password = driver.findElement(By.xpath("//*[@id=\"login-password\"]"));

       Password.sendKeys("Test@1234");

       WebElement LoginButton = driver.findElement(By.xpath("//*[@id=\"login-submit\"]"));

       LoginButton.click();



        Thread.sleep(10000);


    }

    @AfterTest

    public void closebrowser() {
        driver.quit();

    }

}
