package edu.srini.java8features;

import java.time.LocalDate;
import java.time.LocalTime;

public class LocalDateExample {

	 public static void main(String[] args) {
	        LocalDate today = LocalDate.now(); // Current date
	        System.out.println("Today's date: " + today);

	        LocalDate specificDate = LocalDate.of(2024, 12, 3);
	        System.out.println("Specific date: " + specificDate);

	        // Add days
	        LocalDate nextWeek = today.plusDays(7);
	        System.out.println("Next week's date: " + nextWeek);

	        // Check if leap year
	        System.out.println("Is 2024 a leap year? " + specificDate.isLeapYear());
	    
	 
	 
	        LocalTime now = LocalTime.now(); // Current time
	        System.out.println("Current time: " + now);

	        LocalTime specificTime = LocalTime.of(14, 30, 15);
	        System.out.println("Specific time: " + specificTime);

	        // Subtract hours
	        LocalTime earlier = now.minusHours(2);
	        System.out.println("Two hours earlier: " + earlier);
	 }
}
