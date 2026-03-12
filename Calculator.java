package com.capgemini.calculator;

public class Calculator {
	public int add(int a,int b) {
		return a+b;
	}
	public int sub(int a,int b) {
		return a-b;
	}
	public int multiply(int a,int b) {
		return a*b;
	}
	public int divide(int a,int b) {
		int c=0;
		try {
			c= a/b;
		}
		catch(ArithmeticException e) {
			System.out.println(e);
		}
		return c;
	}
//	public static void main(String[] args) {
//		Calculator cal = new Calculator();
//		System.out.println(cal.add(1,4));
//		System.out.println(cal.sub(10,8));
//	}
}
