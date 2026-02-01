package edu.srini.java8features;

import java.util.Optional;

public class OptionalExample1 {
	  
	public static void main(String[] args) {
	        // Creating an Optional with a value
	        Optional<String> optional = Optional.of("Hello, Optional!");
	        System.out.println(optional.isPresent()); // Output: true
	        System.out.println(optional.get());       // Output: Hello, Optional!

	        // Creating an Optional with a null value
	        Optional<String> optionalNullable = Optional.ofNullable(null);
	        System.out.println(optionalNullable.isPresent()); // Output: false

	        // Creating an empty Optional
	        Optional<String> emptyOptional = Optional.empty();
	        System.out.println(emptyOptional.isPresent());    // Output: false
	    }
	  
}
