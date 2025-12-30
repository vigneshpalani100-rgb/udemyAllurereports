package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Listeners({io.qameta.allure.testng.AllureTestNg.class})

public class TutorialNinjaTest extends BaseTest {

    @Test(priority = 1,description = "Verify homepage loads correctly")
    @Epic("Website Testing")
    @Feature("Homepage")
    @Story("User opens OrangeHRM")
    @Severity(SeverityLevel.CRITICAL)
    

    public void openHomePageTest() throws InterruptedException {

        Allure.step("Navigate to website");
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        Allure.step("Validate title");
        String title = driver.getTitle();
        Allure.addAttachment("Page Title", title);

        takeScreenshot();

        Assert.assertTrue(title.contains("OrangeHRM"), "Title validation passed!");
        
        Thread.sleep(5000);
		// enter username
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		
		
		// enter password
		
		driver.findElement(By.name("password")).sendKeys("admin123");
		
	
		// click on login button
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		takeScreenshot();

Thread.sleep(5000);
driver.findElement(By.xpath("//span[normalize-space()='Leave']")).click();
Thread.sleep(5000);
driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("John");

takeScreenshot();



Thread.sleep(3000);
driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
takeScreenshot();
driver.findElement(By.linkText("Logout")).click();
}

        
    }
