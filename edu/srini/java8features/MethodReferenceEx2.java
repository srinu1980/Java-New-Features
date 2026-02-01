package edu.srini.java8features;

@FunctionalInterface 
interface MyInterface2{  
    void display();  
}  
public class MethodReferenceEx2 {  
    
	public void myMethod(){  
	System.out.println("Instance Method");  
    }  
    
    public static void main(String[] args) {  
    	MethodReferenceEx2 obj = new MethodReferenceEx2();   

    	// Method reference using the object of the class
	MyInterface2 ref = obj::myMethod;  
	// Calling the method of functional interface  
	ref.display();  
    }  
}