//Array:Array is used to store the similar data type values in a single variable we can declare the arrays like int array
//String array,char array.....
 //ex:- int i[]=new int[4] -->size of the array

package CoreJava;

public class ArrayConcept {

	public static void main(String[] args) {
		int i[]=new int[4];
		   i[0]=20;
		   i[1]=30;
		   i[2]=40;
		   i[3]=50;
		   
		 System.out.println(i.length);    //it gives size of the array.
		 //System.out.println(i[4]);     //it will the exception array.index out of bond.
		 
		 //To print all the values from the above array using for loop.
		 for(int j=0;j<i.length;j++)
		 {
			 System.out.println(i[j]);
		 }
		
          double d[]=new double[3];
                d[0]=12.55;
                d[1]=12.65;
                d[2]=13.75;
                System.out.println(d.length);
                
          char c[]=new char[4];
              c[0]='A';
              c[1]='B';
              c[2]='C';
              c[3]='D';
              System.out.println(c[0]);
              
           String s[]=new String[5];
                 s[0]="welcome";
                 s[1]="to";
                 s[2]="selenium";
                 s[3]="automation";
                 s[4]="testing";
                 
                 System.out.println(s.length);
                 System.out.println(s[3]);
       }

}
