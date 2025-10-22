/*Inheritance:It Means it is a mechanisim of a child class which can access 
all the properties of parent class A child class can inherit the properties 
from parent class is called inheritance but a parent class cannot inherit 
the properties from child class

Methodoverriding: When the method is present in parent class as well as 
child class with the same name and same number of arguments
is called method overrding*/

package OopsConcepts;

public class TestCarMethodOverriding {

	public static void main(String[] args) {

		BMW b = new BMW();
		b.start();
		b.stop();
		b.refeal(); // This is called compile time polymorphism or static polymormorpism
		b.Theafsafty();
		b.Enginee();

		Car c = new Car();
		c.Start();
		c.stop();
		c.refeal();
		/* c.Theafsafty(); // This method is invalid because it is available in BMW
		  child class it is not possible to calling using parent
		  class reference variable with child class method a parent cannot access the
		 *  child class methods
		 */

		Car c1 = new BMW();
		c1.Start();
		c1.stop(); // This is called child class object can be refered by parent class reference
					// variable it is called
		c1.refeal(); // dynamic polymorphism or runtime polymorphism
		// c1.Theafsafty(); //invaid

	}

}
