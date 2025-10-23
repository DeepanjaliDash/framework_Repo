package parameter;

import org.testng.annotations.Test;

public class ReceiverParameterFromCmdTest {
	
	@Test
	public void RCVparameter() {
	String browser = System.getProperty("browser");  
    String url = System.getProperty("url"); 
    String username = System.getProperty("username");
    String password = System.getProperty("password");
	
    // Just printing credentials
    System.out.println("Browser used: " + browser);
    System.out.println("URL opened: " + url);
    System.out.println("Username: " + username);
    System.out.println("Password: " + password);

}
}