/*MethodOverLoading: when method name is same with different arguments or 
different input parameters within the same class is called 
method overloading*/

package OopsConcepts;

public class MethodOverLoading {

	public static void main(String[] args) {

		MethodOverLoading mv = new MethodOverLoading();
		mv.sum();
		mv.sum(10);
		mv.sum(30, 40);
	}

	public void sum() {
		System.out.println("sum method"); // 0 input parameter
	}

	public void sum1() {
		System.out.println("sum1");// it is not allowed in java
		System.out.println("*******************");
	}
	/*
	 * public void add(int i) {
	 * 
	 * System.out.println("i"); // these two methods not allowed in java because we
	 * are passing same method name and same no of arguments so duplicate methods
	 * are not allowed within the same class } //public void add(int i) {
	 * System.out.println("i"); }
	 */

	public void sum(int i) {
		System.out.println("sum method.....1 input perameter"); // 1 input parameter
	}

	public void sum(int i, int l) {
		System.out.println("sum method.......2 input paremeters");// 2 input parameter
	}

}
