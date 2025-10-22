/*Functions or methods in java:Method is nothing but a collection of statements that are grouped together and perform an 
 * operation. Inside the method only we are writing the business logics.
Types of methods: No input-->No output
                 No input-->getting output
                 Passing input-->getting output.*/

package CoreJava;

public class FunctionsinJava {

	public static void main(String[] args) {

		FunctionsinJava obj = new FunctionsinJava();
		obj.test();
		int l = obj.pqr();
		System.out.println(l);
		System.out.println("*********");

		String s1 = obj.qa();
		System.out.println(s1);
		System.out.println("***********");

		int p = obj.division(30, 40);
		System.out.println(p);
		System.out.println("*************");
	}

	public void test() { // void means it does't return any value
		System.out.println("Test Method");
	}

	public void test(int i) { // 1 parameter
		System.out.println("test method");
	}

	public void test(int i, int j) { // 2 parameters with same method name
		System.out.println("test method");
	}

	public void test(String s, String t) { // 2 parameters with same method name
		System.out.println("test method");
	}
// method overloading: when the same class methods are having same name with different parameters 
	public int pqr() {

		System.out.println("pqr method");
		int a = 10;
		int b = 20;
		int c = a + b;
		return c;
	}

	public String qa() {
		System.out.println("qa method");
		String s = "selenium";
		return s;
	}

	public int division(int x, int y) {
		System.out.println("division method");
		int d = x / y;
		return d;
	}

}