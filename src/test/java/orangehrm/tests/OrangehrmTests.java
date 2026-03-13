package orangehrm.tests;

import java.util.Random;

import org.testng.Assert;
import org.testng.annotations.Test;

import orangehrm.base.BaseTest;
import orangehrm.pages.AdminPage;
import orangehrm.pages.DashboardPage;
import orangehrm.pages.DeleteUser;
import orangehrm.pages.LeavePage;
import orangehrm.pages.LoginPage;
import orangehrm.pages.LogoutPage;
import orangehrm.pages.PIMPage;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;


public class OrangehrmTests extends BaseTest {
	LoginPage lp;
	String adminUserName = "Admin";
	String adminPassword = "admin123";
	
	public void loginAutomation(String adminUser,String adminPassd) throws InterruptedException {
    	
		lp = new LoginPage(driver);

        lp.Login(adminUser,adminPassd ); 
      
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"), "Login was not successful!");
        Thread.sleep(2000);
	}
	@Test(priority = 1)
		public void adminLogin() throws InterruptedException {
		loginAutomation(adminUserName,adminPassword);
	}
        
        
    
	DashboardPage dp;
	@Test(priority = 2)
	
	  public void verifyDashboardWidgets() throws InterruptedException {
	      dp = new DashboardPage(driver);
	      int widgetCount = dp.getWidgetCount();
	      Assert.assertTrue(widgetCount > 0, "Dashboard widgets not found!");
	      Thread.sleep(2000);
	  }

	  @Test(priority = 3)
	  public void navigateToPIM() throws InterruptedException {
		  
	      dp.clickPIM();
	      Assert.assertTrue(driver.getCurrentUrl().contains("pim"), "Failed to reach PIM!");
	      Thread.sleep(2000);
	}
	  @Test(priority = 4)
	  public void navigateToLeave() throws InterruptedException {
		  dp.clickLeave();
		  Assert.assertTrue(driver.getCurrentUrl().contains("leave"), "Failed to reach ");
		  Thread.sleep(2000);
	  }
	  LeavePage lev;
	  @Test(priority = 5)
	  
	  public void leave() throws InterruptedException {
		  lev = new LeavePage(driver);
		  lev.applyLeave("US - Vacation","2026-12-03","2026-09-12","9999");
	  }
	  String firstName = "temp";
	  String middleName = "emp";
	  String lastName = "1";
	  PIMPage pp;
	  @Test(priority = 6)
	  public void addNewEmployee() throws InterruptedException {
		  Random rand = new Random();
		  int randomNumber = rand.nextInt(100);
		  String i= Integer.toString(randomNumber);
		  pp = new PIMPage(driver);
		  pp.addEmployee(firstName,middleName,lastName,i);
		  
		  
	  }
	  AdminPage a;
	  String userRole = "Admin";
	  String userName = "emp temp user";
	  String password = "emptemp@50";
	  String status = "Enabled";
	  @Test(priority = 7)
	  
	  public void admain() throws InterruptedException {
		  String fullName = firstName +" "+middleName+" "+lastName;
		  a = new AdminPage(driver);
		  a.addUser(userName,password,userRole,firstName,fullName,status);
	  }
	  LogoutPage lout;
	  public void logout() throws InterruptedException {
		  lout = new LogoutPage(driver);
		  lout.logOut();
	  }
	  
	  @Test(priority = 8)
	  public void logOut() throws InterruptedException {
		  logout();
	  }
	  @Test(priority = 9)
	  public void loginWithNewUser() throws InterruptedException {
		  loginAutomation(userName,password);
		  
	  }
	  @Test(priority = 10)
	  public void logoutNewUser() throws InterruptedException {
		  logout();
	  }
	  
	  @Test(priority = 11)
	  public void callLoginAutomation() throws InterruptedException {
		  adminLogin();
	  }
	  DeleteUser du;
	  @Test(priority = 12)
	  public void deleteNewUser() throws InterruptedException {
		  du = new DeleteUser(driver);
		  du.deleteUserByUsername(userName);
		  
	  }
	  
	  @Test(priority = 13)
	  	public void lastLogout() throws InterruptedException {
		  logout();
		  Thread.sleep(2000);
	  }

	  
	  
	  
	  
	 @BeforeClass 
	 public void start() throws InterruptedException {
	        setUp(); 
	    }

	 @AfterClass
	 public void close() {

	      tearDown(); 
	    }
}
