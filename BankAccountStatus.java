package com.codegnan.assignment4;

public class BankAccountStatus {

	public static void main(String[] args) {
		double balance = 5000; // modify the values

        String status = (balance >= 1000) ? "Good Standing" :
                        (balance >= 500) ? "Low Balance" : "Account Overdrawn";

        System.out.println("Account Balance: $" + balance);
        System.out.println("Account Status: " + status);

	}

}
