package com.capgemini.calculator;

import java.util.Random;

public class RandomGenerator {
	public int generator() {
		//it returns an output in the range 1-9:
//		int randomNumber = new Random().nextInt() *10;
		double randomNumber = Math.random()*10;

		return (int)randomNumber;
	}
}
