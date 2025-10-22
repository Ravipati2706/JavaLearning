/*Variables:Variables are used to store the values, 
by using these values we can achieve the business requirements.
1:Global variables:The variables which are declared inside the class or 
immediate after the class those variables are called
Global variables.
2:Local variables: the variables which are declared inside the main method 
* these variables are called local variables. 
*/

package CoreJava;

public class VariableConcept { 
	
		String name ="ravi";
		int k = 25;      //These are the global variables or instance variables to access these variables we need to create 
		String age1 = "30"; // object using class name.
	

	public static void main(String[] args) {
		int i=100; //This is local variables we can directly access without create any object.
		System.out.println(i);
		
		VariableConcept vc = new VariableConcept ();
		System.out.println(vc.name);
		System.out.println(vc.k);
		System.out.println(vc.age1);
		

	}

}
