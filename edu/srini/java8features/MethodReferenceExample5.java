package edu.srini.java8features;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MethodReferenceExample5 {

	public static void main(String args[])
	{
	 List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

     // Convert names to uppercase using method reference
     List<String> uppercasedNames = names.stream()
                                         .map(String::toUpperCase)
                                         .collect(Collectors.toList());

     uppercasedNames.forEach(System.out::println);

	}
}