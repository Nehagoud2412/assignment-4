package com.codegnan.assignment4;

public class TemperatureClassification {

	public static void main(String[] args) {
		 int temperature = -1; 

	        String classification = (temperature > 30) ? "Hot" :
	                                (temperature >= 15) ? "Moderate" : "Cold";

	        System.out.println("Temperature: " + temperature + "°C");
	        System.out.println("Classification: " + classification);

	}

}
