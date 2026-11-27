package tests;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.time.Duration;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import ExcelUtil.ExcelReader;

public class SearchProductsTest extends BaseTest{
	
	
	@Test
	void UserName_Password() throws InterruptedException, AWTException, IOException{
		ExcelReader reader = new ExcelReader();
		Map<String,String> testdata = reader.getExcelData();
		driver.findElement(By.xpath("//div[@id='nav-link-accountList']")).click();
		Thread.sleep(1000);
		System.out.println("username:"+testdata.get("username"));
		driver.findElement(By.xpath("//input[@id='ap_email_login']")).sendKeys(testdata.get("username"));
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@id='continue']")).click();
		Thread.sleep(2000);
		
		Robot rb = new Robot();
		rb.keyPress(KeyEvent.VK_ESCAPE);
		rb.keyRelease(KeyEvent.VK_ESCAPE);
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@id='ap_password']")).sendKeys(testdata.get("password"));
		Thread.sleep(3000);		
		driver.findElement(By.xpath("//span[@id='auth-signin-button']")).click();                                                                              
	
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("Laptop");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='nav-search-submit nav-sprite']")).click();
		Thread.sleep(3000);
		dropdownSelection();
	}
	
	
	void dropdownSelection() throws InterruptedException {
		WebElement dropdown = driver.findElement(By.xpath("//select[@id='s-result-sort-select']"));
				
		Select option = new Select(dropdown);
		
		option.selectByIndex(1);
		Thread.sleep(5000);
		
	}

}
