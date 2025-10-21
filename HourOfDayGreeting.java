package com.codegnan.assignment4;

public class HourOfDayGreeting {

	public static void main(String[] args) {
		int hour = 6; // 24-hour format

        String greeting = (hour >= 5 && hour < 12) ? "Good Morning" :
                          (hour >= 12 && hour < 17) ? "Good Afternoon" :
                          (hour >= 17 && hour < 22) ? "Good Evening" : "Good Night";

        System.out.println("Hour: " + hour);
        System.out.println(greeting);

	}

}
