package com.simplilearn.TTDDemo;

import java.util.HashMap;
import java.util.Map;

public class LoginService {
	
	private Map<String, String> users = new HashMap<>();
	
	public LoginService() {
		
		users.put("admin", "password123");
		users.put("Rahul", "Rahul@123");		
	}
	
	public boolean login(String username, String password) {
		
		return users.containsKey(username) && users.get(username).equals(password);
	}

}
