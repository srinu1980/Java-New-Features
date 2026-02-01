package edu.srini.java8features;

import java.util.Optional;

public class AvoidNullChecksExample {

	 public static void main(String[] args) {
	
		 String value = null;

	        // Using Optional to handle potential null value
	        Optional<String> optionalValue = Optional.ofNullable(value);

	        String result = optionalValue.orElse("Default Value");
	        System.out.println(result); // Output: Default Value
	    
	 
	 }
	 
}
