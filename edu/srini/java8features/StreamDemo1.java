package edu.srini.java8features;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamDemo1 {
	   public static void main(String[] args) {
	        List<String> names = Arrays.asList("John", "Jane", "Tom", "Alice", "John");

	        // Filter names starting with "J" and collect them into a new list
	        List<String> filteredNames = names.stream()
	                                          .filter(name -> name.startsWith("J"))
	                                       //   .map(String::toUpperCase)
	                                          .collect(Collectors.toList());

	        System.out.println(filteredNames); // Output: [John, Jane, John]
	   }
}
