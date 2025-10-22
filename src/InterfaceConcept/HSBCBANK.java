package InterfaceConcept;

public class HSBCBANK implements USBANK,BrazilBank {
	
	public void credit() {
		System.out.println("HSBC----credit");
	}
   public void debit() {
	   System.out.println("HSBC-----debit");          //USBANK Interface methods
   }
   public void transfermoney() {
	   System.out.println("HSBC-----transfermoney");
	   
   }
   
   
   public void EducationLoan() {
	   System.out.println("HSBC------EducationLoan");
   }                                                      //HSBCBANK interface methods
   public void HouseLoan() {
	   System.out.println("HSBC------HouseLoan");
   }
   
   
   public void MutualFunds() {
	   System.out.println("HSBC------MutualFunds");       // BrazilBank interface method
   }
}
