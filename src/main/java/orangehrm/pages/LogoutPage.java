package orangehrm.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogoutPage {
	WebDriver driver;
	
	
	
	
	  @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/i")
	    private WebElement dropDwn;
//	  @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/ul/li[4]/a")
	  @FindBy(xpath = "//a[contains(text(),'Logout')]")
	  private WebElement logoutButton;
	  
	  
	  
	  
	    public LogoutPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	      
	    }
	    
	    public void logOut() throws InterruptedException {
	    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	    	
	    	wait.until(ExpectedConditions.elementToBeClickable(dropDwn));
	    	Thread.sleep(5000);
	    	dropDwn.click();
	    	wait.until(ExpectedConditions.elementToBeClickable(logoutButton));
	    	Thread.sleep(2000);
	    	logoutButton.click();
	    
	        
	        
	        
	        
	        
	        
	        
	    }
	
	
	
	
}
