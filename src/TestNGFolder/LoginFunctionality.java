package TestNGFolder;

import org.testng.annotations.Test;


public class LoginFunctionality {
	
	@Test
	public void loginWithValidCredential()
	{
		System.out.println("Successfully Logged In.");
	}
	
	@Test
	public void loginWithInValidCredential()
	{
		System.out.println("Not able to logged In.");
	}
	
}
