
package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	//initialize driver using constructor
	public HomePage(WebDriver driver) {
		this.driver=driver;
		wait = new WebDriverWait(driver,Duration.ofSeconds(60));
	}
	
	
	public void slt_cat() {
        //select category
		WebElement sl_cat=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Jewelry']")));
		JavascriptExecutor js= (JavascriptExecutor) driver; 
		js.executeScript("arguments[0].click();", sl_cat);
		
	
	}
	
	//select product
	public void select_product() {
		WebElement sl_prod=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//p[text()='toys'])[1]")));
		sl_prod.click();
	}
	
	//validate product name displayed
	public boolean isProductNameDisplayed() {
		WebElement nam=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[text()='supratoycar']")));
		return nam.isDisplayed();
		
	}
	
	//validate product price displayed
	public boolean isProductPriceDisplayed() {
		WebElement pr=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='$']")));
		return pr.isDisplayed();
		
	}

}
