package CodingPractice;

public class FebnocciSeries {

	public static void main(String[] args) {
		
		//consicutive number counting is febnocci series
		
		int n =10;
		int a = 0;
		int b = 1;
		int c;
		
		for(int i = 1; i <=n; i++) {
			System.out.println(a);
			c = a+b;
			a = b;
			b = c ;
			
		}

	}

}
