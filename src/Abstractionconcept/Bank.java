package Abstractionconcept;

public abstract class Bank {
	
	/* Abstraction : Hiding some implementation logic   in abstract class 
	 * at least one method is compulsory
	 * here there is only method prototype no method body we cant write 
	 * actaul logic over here 
	 * we can implement this method in child clss only 
	 In abstraction we can achive only partial abstraction we cant do 100% abstraction
	 Abstract class can have abstract methods and non abstract methods
	 We can not create the object of Abstract class*/

	public abstract void loan();
	
	
//Non abstract methods
	public void debit() {

		System.out.println("Bank----debit");

	}

	public void credit() {
		System.out.println("Bank----credit");
	}

}
