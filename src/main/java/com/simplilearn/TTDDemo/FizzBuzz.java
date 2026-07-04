package com.simplilearn.TTDDemo;

public class FizzBuzz {
	
	static String of(int num) {
		if (num % 15 == 0) return "FizzBuzz";
		if (num % 3 == 0) return "Fizz";
		if (num % 5 == 0) return "Buzz";
		return String.valueOf(num);
	}

}
