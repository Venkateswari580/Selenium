package SampleProject.SeleniumPractice;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertions {
	@Test
	void testtitle() {
		String expected_title="Opencart";
		String actual_title="Opencart";
		Assert.assertEquals(expected_title, actual_title);
		Assert.assertNotEquals(expected_title, actual_title);
		Assert.assertTrue(true);
		Assert.assertFalse(true);
		Assert.assertTrue(1==2);
		Assert.fail();
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(expected_title, actual_title);
		sa.assertAll();
		
		
	}

}
