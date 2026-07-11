package CodingPractice;

public class StringPalindrome {

	public static void main(String[] args) {
		
		String s = "madam";
		
		String reversed = new StringBuilder(s).reverse().toString();
		
		if (s.equals(reversed)) {
			
			System.out.println(s + " is a plaindrome");
			
		} else {

			System.out.println(s + " is not a plaindrome");
		}
	}

}
