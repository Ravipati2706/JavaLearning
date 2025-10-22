package ExceptionHandling;

public class ThrowsKeyword {

	public static void main(String args[]) {
                                                                    
		ThrowsKeyword obj = new ThrowsKeyword();
		obj.sum();
		System.out.println("sum method");
	}

	public void sum() {

		try {
			div();
		} catch (Throwable e) {
			System.out.println(e.getMessage());
		}
	}

	public void div() throws ArithmeticException {

		int i = 9 / 0;

		System.out.println(i);
	}

}
