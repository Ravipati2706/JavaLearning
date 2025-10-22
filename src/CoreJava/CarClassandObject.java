//Class:A class is a kind of physical entity,where we have to define the properties like we have to define no of methods and 
//variables.
//Object:it means creating the physical entity of any particular class 

package CoreJava;

public class CarClassandObject {
	int model;
	int wheel;

	public static void main(String[] args) {

		CarClassandObject a = new CarClassandObject();
		CarClassandObject b = new CarClassandObject();
		CarClassandObject c = new CarClassandObject();

		a.model = 2017;
		a.wheel = 4;

		b.model = 2018;
		b.wheel = 4;

		c.model = 2019;
		c.wheel = 4;
		System.out.println(a.model);
		System.out.println(a.wheel);
		System.out.println(b.model);
		System.out.println(b.wheel);
		System.out.println(c.model);
		System.out.println(c.wheel);

	}

}
