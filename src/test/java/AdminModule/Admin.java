package AdminModule;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

import com.crm.BaseClass.HomepageBase;
import com.crm.FileUtility.ReadFromExcel;
import com.crm.javaUtility.GenerateDynamicData;
import com.crm.pom.AdminPom;
import com.crm.pom.HomepagePom;

public class Admin extends HomepageBase {

    @Test
    public void tc_0020() throws EncryptedDocumentException, IOException, InterruptedException {

        HomepagePom home = new HomepagePom(driver);
        home.admin().click();

        AdminPom admin = new AdminPom(driver);
        admin.Add_plus().click();

        Actions act = new Actions(driver);
        

        act.click(admin.UserRole()).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
        act.click(admin.Status()).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
        String password = ReadFromExcel.single("Sheet1", 1, 2);
        admin.Password().sendKeys(password);
        String empName = ReadFromExcel.single("Sheet1", 1, 3);
        admin.Employee_name().sendKeys(empName);

        // Wait for suggestion & select
        Thread.sleep(2000);
        act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();

        String username = GenerateDynamicData.dynamicName(
                ReadFromExcel.single("Sheet1", 1, 4));
        System.out.println(username);

        admin.Username().sendKeys(username);
        admin.Confirm_password().sendKeys(password);

       
        admin.Save().click();

        // Validation
        List<WebElement> adminUser =
                driver.findElements(By.xpath("//div[text()='" + username + "']"));

        assertTrue(adminUser.size() > 0, "Admin is not created");

        Reporter.log("Admin is created successfully", true);
    }
}
