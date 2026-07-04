package com.simplilearn.TTDDemo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class FizzBuzzTest {
	
	@Test
	public void testFizzBuzz() {
		Assert.assertEquals(FizzBuzz.of(3), "Fizz");
		Assert.assertEquals(FizzBuzz.of(5), "Buzz");
		Assert.assertEquals(FizzBuzz.of(15), "FizzBuzz");
		Assert.assertEquals(FizzBuzz.of(45), "FizzBuzz");
		Assert.assertEquals(FizzBuzz.of(11), "11");
	}

}
