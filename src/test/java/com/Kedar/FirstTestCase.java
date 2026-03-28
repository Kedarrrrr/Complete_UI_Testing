package com.Kedar;

import org.testng.annotations.Test;

public class FirstTestCase {

	@Test(priority=-1)
	void open() {
		System.out.println("Web opened!");
	}
	@Test(priority=1)
	void login() {
		System.out.println("Logged IN");
	}
	@Test(priority=3)
	void check() {
		System.out.println("Test Case running");
	}
	@Test(priority=5)
	void logout() {
		System.out.println("logged out!");
	}
}
