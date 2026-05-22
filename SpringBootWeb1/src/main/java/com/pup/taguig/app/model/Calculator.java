package com.pup.taguig.app.model;

public class Calculator {
	
	private int num1;
	private int num2;
	
	public Calculator(int num1, int num2) {
		super();
		this.num1 = num1;
		this.num2 = num2;
	}
	public int add() {
		return num1 + num2; 
	}
	
	public int subtract() {
		return num1 - num2;
	}
	
	public int multiply() {
		return num1 * num2;
	}
	
	public int divide() {
		if (num2 == 0) {
			return 0;
		} else {
			return num1 / num2;
		}
	}
}
