package com.runner;

import com.calculator.Calculator;

public class Runner {
	public static void main(String[] args) {
		Calculator cal = new Calculator();
		int result = cal.add(10, 30);
		System.out.println("Output Is:" + result);

	}

}
