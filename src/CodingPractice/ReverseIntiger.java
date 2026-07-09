package CodingPractice;

public class ReverseIntiger {

	public static void main(String[] args) {

		// First approach using standard algorithom
		int num = 12345;
		int rev = 0;

		while (num != 0) {

			rev = rev * 10 + num % 10;
			num = num / 10;
		}

		System.out.println("Reverse number is::" +rev);

		// 2nd approach using stringBuffer

		int num1 = 12345;
		System.out.println(new StringBuffer(String.valueOf(num1)).reverse());

	}

}
