package FrameWork;

import org.testng.Assert;

public class AssertUtil {

	public static void assertTrue(boolean condition, String message) {
		Assert.assertTrue(condition, message);
	}

	public static void assertEquals(String Expected, String Actual, String Message) {
		Assert.assertEquals(Expected, Actual, Message);
	}

}
