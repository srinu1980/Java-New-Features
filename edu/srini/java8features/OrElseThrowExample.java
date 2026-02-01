package edu.srini.java8features;

import java.util.Optional;

public class OrElseThrowExample {

	  public static void main(String[] args) {
	        Optional<String> optional = Optional.ofNullable(null);

	        // Throw an exception if the value is not present
	        String value = optional.orElseThrow(() -> new IllegalArgumentException("Value is not present"));
	    }
}
