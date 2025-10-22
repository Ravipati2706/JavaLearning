/*Interface is nothing but blueprint of class , in Interface we are giving 
only method definition or method prototype 
Interface variables are by default static variables  no need  to write 
static keyword and we cannot change the values of those variables
No static methods in Interface , There is no main method in Interface 
Interfaces are abstracting nature we cannot create object of interfaces 
If we want to create any relation ship to one parent interface to child class 
we are using implements keyword if a particular class is implementing any 
interface its mandatory to define all the methods of interface */

package InterfaceConcept;

public interface USBANK {
	int minBal=1000;
	public void credit();
	public  void debit();
	public void transfermoney();
	
	

}
