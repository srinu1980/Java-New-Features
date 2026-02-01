package edu.srini.java8features;

interface functionInterface1
{
	int incrementByFive(int n);
}
public class LambdaDemo2 {

	public static void main(String[] args) {
		
		functionInterface1 func=(int x) -> x+5;
		
		System.out.println(func.incrementByFive(20));
		
	}

}
