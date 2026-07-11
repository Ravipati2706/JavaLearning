package CodingPractice;

public class ReverseString {

	public static void main(String[] args) {

		// First method using for loop
		String S = "Selenium";
		String rev = "";
		
		//System.out.println(S.rev); 
		
		/*
		 * it wont work because s.rev class not available in string class why because
		 * string is immutable // String rev = "";
		 */		 
		
		  int len = S.length();
		  
		  for (int i = len-1; i>=0; i--) {
		  
		  rev = rev+S.charAt(i); }
		  
		  System.out.println(rev);
		 

		// Second method using string buffer class:

		//StringBuffer sf = new StringBuffer(S);
		//System.out.println(sf.reverse());
		
		/*
		 *  Rev function is working for StringBuffer because it is mutable in 
		 * StringBuffer class it has rev function that's why it worked for reverse 
		 * function
		 */
	}

}
