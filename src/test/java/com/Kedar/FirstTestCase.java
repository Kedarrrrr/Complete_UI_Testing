package com.Kedar;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class FirstTestCase {

	@Test(priority=-1)
	void open() {
		System.out.println("Web opened!");
		Assert.assertEquals(1,2);
	}
	@Test(priority=1)
	void login() {
		System.out.println("Logged IN");
		SoftAssert sa = new SoftAssert();
		sa.assertEquals("ram", "sham");
		System.out.println("running this after false output");
		sa.assertAll();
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
