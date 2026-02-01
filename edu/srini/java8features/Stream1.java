package edu.srini.java8features;

import java.util.ArrayList;
import java.util.List;

public class Stream1 {

	public static void main(String[] args) {

	List<String> names = new ArrayList<String>();
			names.add("Ajeet");
			names.add("Negan");
			names.add("Aditya");
			names.add("Steve");
			int count = 0;

			for (String str : names) {
			   if (str.length() < 6) 
				count++; 
			}
		        System.out.println("There are "+count+" strings with length less than 6");
		   
		        
		      //Using Stream and Lambda expression
		    	long counts = names.stream().filter(str->str.length()<6).count();
		    	System.out.println("There are "+counts+" strings with length less than 6");

	}

}
