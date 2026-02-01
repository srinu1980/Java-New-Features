package edu.srini.java8features;

	@FunctionalInterface 
	interface MyInterface3
	{  
	    Hello display(String say);  
	}  
	class Hello
	{  
	    public Hello(String say)
	    {  
	        System.out.print(say);  
	    }  
	}  
	public class MethodReferenceEx5 
	{
	    public static void main(String[] args) 
	    { 
	    	//Method reference to a constructor
	        MyInterface3 ref = Hello::new;  
	        ref.display("Hello World!");  
	    }  
	}