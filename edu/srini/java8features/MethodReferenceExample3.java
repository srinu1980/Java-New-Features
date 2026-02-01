package edu.srini.java8features;

import java.util.Arrays;
import java.util.List;

public class MethodReferenceExample3 {

	 public static void main(String[] args) {
	        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

	        // Using method reference for String's instance method
	        names.forEach(System.out::println);
	    }
}
