package orangehrm.pages;



	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class LoginPage {
		WebDriver driver;
		
		@FindBy(name="username")
		WebElement usernamebox;
		@FindBy(xpath="//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input")
		WebElement passwordbox;
		@FindBy(css="button[type='submit']")
		WebElement loginbutton;
		public LoginPage(WebDriver driver)
		{
			this.driver=driver;
			
			PageFactory.initElements( driver,this);
		}
		public void Login(String username,String password) throws InterruptedException
		{
			Thread.sleep(2000);
			usernamebox.sendKeys(username);
			passwordbox.sendKeys(password);
			loginbutton.click();
			
		}}