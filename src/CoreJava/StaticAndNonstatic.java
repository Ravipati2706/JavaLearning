package CoreJava;

public class StaticAndNonstatic {
	//Global variables: The scope of global variables will be available across all the 
	// function with same condition.
     String name="Tom";   //Non static global variable
     static int age=25;   //static global variables

	public static void main(String[] args) {
		//how to call static methods and variables?
		//1.directing calling
		 sum();
		 //2.calling by class name
		 StaticAndNonstatic.sum();

		 System.out.println(age);
		 System.out.println(StaticAndNonstatic.age);
		 
		 //how to call non static methods and variables?
		 StaticAndNonstatic obj=new StaticAndNonstatic();
		 obj.sendmail();
		 System.out.println(obj.name);
		 // can i access static methods by using object reference?yes
		 obj.sum();
	}
    public void sendmail() { //non static method
    	 System.out.println("sendmail methd");
    }
    public static void sum() { //static method
    	 System.out.println("sum method");
    }
}
