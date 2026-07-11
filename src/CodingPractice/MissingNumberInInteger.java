package CodingPractice;

public class MissingNumberInInteger {

	public static void main(String[] args) {

		/*
		 * / * Logic is simple addition and subtraction means first I will add all my
		 * current array numbers then I will add current array numbers with missing number
		 * then do subtraction means 1st total and second total
		 * 
		 * Ex: int a[] = {1,2,3,4,5,6}; now 1st add current array 1+2+3+4+6 =16 Now 2nd
		 * add current array with missing number 1+2+3+4+6+7 =23 Total1-Total2 that
		 * menas 16-23 = 7
		 */

		int a[] = { 1, 2, 3, 4, 5, 6, 8, 9, 10 };
		int sum = 0;
		for (int i = 0; i < a.length; i++) {
			sum = sum + a[i];
		}
		System.out.println(sum);

		int sum1 = 0;
		for (int j = 1; j <= 10; j++) {
			sum1 = sum1 + j;
		}

		System.out.println(sum1);
		System.out.println("missing number is ::"+(sum1-sum));

	}

}
