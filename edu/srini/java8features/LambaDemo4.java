package edu.srini.java8features;

import java.util.Arrays;
import java.util.List;

public class LambaDemo4 {

	public static void main(String[] args) {

		List<String> names=Arrays.asList("Rahul","Suresh","Mahesh","Aravind","Kartic");
		
		names.
		stream().
		filter(s -> s.length()>6).
		map(s -> s.toUpperCase()).
		forEach(x -> System.out.println(x));
		

	}

}
