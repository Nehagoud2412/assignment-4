package com.codegnan.assignment4;

public class TaxBracket {

	public static void main(String[] args) {
		double income = 2800000; 
        double taxRate = (income < 300000) ? 0.05 :
                         (income <= 1000000) ? 0.10 : 0.15;

        double tax = income * taxRate;

        // Apply special bonus if income is over 2,000,000
        tax += (income > 2000000) ? tax * 0.01 : 0.0;

        System.out.println("Income: Rs. " + income);
        System.out.println("Tax Rate: " + (taxRate * 100) + "%");
        System.out.println("Total Tax to Pay: Rs. " + tax);

	}

}
