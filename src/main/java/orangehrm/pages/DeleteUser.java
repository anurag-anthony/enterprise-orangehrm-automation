package orangehrm.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DeleteUser {
	WebDriver driver;

	   @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[1]/a/span")
	    private WebElement adminMenu;
	   	
	   @FindBy(xpath = "//*[@id=\"app\"]/div[3]/div/div/div/div[3]/button[2]")
	   private WebElement deleteConformButton;
   
    public DeleteUser(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void deleteUserByUsername(String username) throws InterruptedException {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    	
    	Thread.sleep(2000);
    	adminMenu.click();
    	Thread.sleep(2000);

        String xpath = String.format("//div[@role='row'][contains(., '%s')]//button[i[contains(@class, 'bi-trash')]]", username);
        
        WebElement deleteBtn = driver.findElement(By.xpath(xpath));
        deleteBtn.click();
        
        wait.until(ExpectedConditions.elementToBeClickable(deleteConformButton));
        Thread.sleep(2000);
        deleteConformButton.click();
    }
}
