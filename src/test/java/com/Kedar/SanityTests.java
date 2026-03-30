package com.Kedar;

import org.testng.annotations.Test;

public class SanityTests {

	@Test(priority =1, groups= {"sanity"})
	void LoginFacebook() {
		System.out.println("executing facebook login");
	}
	@Test(priority =2, groups = {"sanity"})
	void LoginGmail() {
		System.out.println("executing Gmail login");
	}
	@Test(priority=3, groups = {"sanity"})
	void LoginLinkedIn()
	{
		System.out.println("executing LinkedIn login");
	}
}
