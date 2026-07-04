package com.simplilearn.TTDDemo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginServiceTest {
	
	@Test
	public void testValidLogin() {
		LoginService service = new LoginService();
		boolean result = service.login("admin", "password123");
		Assert.assertTrue(result, "User should be loggedin with valid credentials");
		
	}
	
	@Test
	public void testInvalidLogin() {
		LoginService service = new LoginService();
		boolean result = service.login("admin", "wrongpassword123");
		Assert.assertFalse(result, "User should not be loggedin with invalid credentials");
		
	}

}
