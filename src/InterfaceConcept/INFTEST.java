package InterfaceConcept;

public class INFTEST {

	public static void main(String[] args) {
	
		System.out.println("minBal");
		System.out.println("name");
		
		HSBCBANK hb = new HSBCBANK();
		hb.credit();
		hb.debit();
		hb.transfermoney();
		hb.EducationLoan(); //This is called compile time polymorphism or static binding parrent class object reference variable
		hb.HouseLoan();             // can be refered by  child class methods
		hb.MutualFunds();
		
		
		USBANK ub = new HSBCBANK();
		ub.credit();
		ub.debit();
		ub.transfermoney();
		//ub.Educationloan();
		//ub.MutualFunds();
		
	}

}

