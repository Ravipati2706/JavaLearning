package CodingPractice;

public class RemoveJumkfromString {
	
	public static void main(String[] args) {
		
		/*
		 * To remove junk or unwanted characters from string we have to use Regular
		 * expressions like below Rugular Expression : [^a-zA-Z0-9]
		 */
		
		String s = "@#$%^&*()_Selenium @#$%^&*( Automation*()*^&* Testing";
		
		s = s.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(s);
		
	}

}
