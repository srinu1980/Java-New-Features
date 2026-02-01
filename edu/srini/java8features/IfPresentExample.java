package edu.srini.java8features;

import java.util.Optional;

public class IfPresentExample {

	  public static void main(String[] args) {
	        Optional<String> optional = Optional.of("Hello, World!");

	        // Perform an action only if the value is present
	        optional.ifPresent(value -> System.out.println("Value is: " + value));
	        // Output: Value is: Hello, World!
	    }
}
