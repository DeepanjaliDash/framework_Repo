package mavenCommandsUses;

import org.testng.annotations.Test;

public class ContactTest {

	@Test
	public void creatcontactTest() {
		
	    String url = System.getProperty("url"); 
		String browser = System.getProperty("browser");  
	    String username = System.getProperty("username");
	    String password = System.getProperty("password");
		
	    // Just printing credentials
	    System.out.println("Browser used: " + browser);
	    System.out.println("URL opened: " + url);
	    System.out.println("Username: " + username);
	    System.out.println("Password: " + password);
		System.out.println("excute creatcontactTest");
		
	}
	@Test
	public void modifycontactTest() {
		
		System.out.println("excute modifycontactTest");
		
	}
}
