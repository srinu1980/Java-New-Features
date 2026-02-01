package edu.srini.java8features;

import java.util.function.Consumer;

public class MethodReferenceExample1 {

	 public static void printMessage(String message) {
	        System.out.println("Static Method: " + message);
	    }

	    public static void main(String[] args) {
	        Consumer<String> consumer = MethodReferenceExample1::printMessage;
	        consumer.accept("Hello, World!");
	    }
}
