package edu.srini.java8features;

interface StringConcat
{
	public String concats(String s1, String s2);
}
public class LambaDemo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		StringConcat sc=(s1,s2) -> s1 + s2;
		
		System.out.println(sc.concats("Rahul ","Dravid"));
	}

}
