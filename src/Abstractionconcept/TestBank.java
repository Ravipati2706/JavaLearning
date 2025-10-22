package Abstractionconcept;

public class TestBank {

	public static void main(String[] args) {

		IDFCBANK hb = new IDFCBANK();
		hb.loan();
		hb.credit();
		hb.debit();
		hb.goldloan();

		System.out.println("************");
		
		Bank b = new IDFCBANK(); // dynamic polymorphism it means the child class objest is referred by parent class interface
		b.loan();
		b.credit();
		b.debit();
 //b.goldloan();  not possible idfc individual methos cant called with bank class reference variable it s not possible it is also called top casting

	}

}
