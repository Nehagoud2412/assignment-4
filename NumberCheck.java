package com.codegnan.assignment4;

public class NumberCheck {

	public static void main(String[] args) {
		 int number = 20; 

	        String result = (number > 0) ? "Positive" :
	                        (number < 0) ? "Negative" : "Zero";

	        System.out.println("Number: " + number);
	        System.out.println("The number is: " + result);

	}

}
