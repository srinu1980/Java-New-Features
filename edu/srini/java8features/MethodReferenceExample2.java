package edu.srini.java8features;

import java.util.function.Consumer;

public class MethodReferenceExample2 {
	
	public void display(String message) {
    System.out.println("Instance Method: " + message);
   }

   public static void main(String[] args) {
       MethodReferenceExample2 example = new MethodReferenceExample2();
       Consumer<String> consumer = example::display;
       consumer.accept("Hello, Instance!");
   }
}
