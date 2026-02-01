package edu.srini.java8features;
interface sayaHello
{
	public String greeting();
}
public class LambdaDemo1 {

	public static void main(String[] args) {


		sayaHello say=() ->  "Good Morning !"; 
		
		System.out.println(say.greeting());
		
	}

}
