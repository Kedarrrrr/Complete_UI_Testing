package com.Kedar;

import org.testng.annotations.Test;

public class RegressionTests {

	@Test(priority= 4, groups= {"regression"})
	void SignUpfacebook() {
		System.out.println("Signup facebook");
	}
	
	@Test(priority= 5, groups= {"regression"})
	void SignUpGmail() {
		System.out.println("Signup Gmail");
	}
	
	@Test(priority= 5, groups= {"regression"})
	void SignUpLinkedIn() {
		System.out.println("Signup LinkedIn");
	}
	
}
