package edu.srini.java8features;

import java.util.Arrays;
import java.util.List;

public class StreamDemo2 {

	 public static void main(String[] args) {
	        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

	        // Calculate the sum of all numbers
	        int sum = numbers.stream()
	                         .reduce(0, Integer::sum);

	        System.out.println(sum); // Output: 15
	    }
}
