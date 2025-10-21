package com.codegnan.assignment4;

public class DiscountCalculation {

	public static void main(String[] args) {
		
		        double totalAmount = 950; //you can modify the value to change the output
		        double discount = (totalAmount >= 1000) ? 0.20 :
		                          (totalAmount >= 500) ? 0.10 : 0.0;

		        double discountedPrice = totalAmount - (totalAmount * discount);

		        System.out.println("Total Amount: Rs. " + totalAmount);
		        System.out.println("Discount Applied: " + (discount * 100) + "%");
		        System.out.println("Amount to Pay: Rs. " + discountedPrice);
		    }
	}


