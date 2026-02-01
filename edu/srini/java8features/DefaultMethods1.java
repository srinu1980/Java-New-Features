package edu.srini.java8features;

interface MyInterf1
{  
    /* This is a default method so we need not
     * to implement this method in the implementation 
     * classes  
     */
    default void newMethod(){  
        System.out.println("Newly added default method");  
    }  
    /* Already existing public and abstract method
     * We must need to implement this method in 
     * implementation classes.
     */
    void existingMethod(String str);  
}  


interface MyInterf2{  
	 
    default void newMethod(){  
        System.out.println("Newly added default method");  
    }  
    void disp(String str);  
} 
public class DefaultMethods1 implements MyInterf1, MyInterf2{ 
	// implementing abstract method
    public void existingMethod(String str){           
        System.out.println("String is: "+str);  
    }  

public void disp(String str){
    	System.out.println("String is: "+str); 
    }


    @Override
public void newMethod() {
	// TODO Auto-generated method stub
	MyInterf1.super.newMethod();
}

	public static void main(String[] args) {  
    	
		DefaultMethods1 obj = new DefaultMethods1();
    	
    	//calling the default method of interface
        obj.newMethod();     
       
        //calling the abstract method of interface
        obj.existingMethod("Java 8 is easy to learn"); 
  
    }  
}