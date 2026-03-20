package Utility;

import org.testng.Assert;

public class HandleExceptions {

	public static void Exception(Exception e) {
		e.printStackTrace();
		Assert.fail("Test failed due to exception: " + e.getMessage());
	}
}
