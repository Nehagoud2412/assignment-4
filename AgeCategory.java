package com.codegnan.assignment4;

import java.util.Scanner;
public class AgeCategory {

	public static void main(String[] args) {
		Scanner scanner =new Scanner(System.in);
		int age = 12; // You can change this value to test different ages

		        String category = (age < 12) ? "Child" :
		                          (age <= 19) ? "Teenager" :
		                          (age <= 64) ? "Adult" : "Senior";

		        System.out.println("Age: " + age + ", Category: " + category);
		    }
		

	}


