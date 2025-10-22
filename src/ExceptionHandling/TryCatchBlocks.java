package ExceptionHandling;

/*Exception handling is nothing but when we are executing some bunch of code at some pointline 
 * we may get exception whether it might be any kind of exception like 
 * ex:Arthrmrtic exception,null pointer exception, ArrayIndexOutofBoundException.....etc 
 * in that case to handle such kind of exceptions 
we can use exception handling with different methods like try catch blocks and throws*/

public class TryCatchBlocks {

	public static void main(String[] args) {
		
		//uncaught exception
		//int i =9/0;
		//System.out.println(i);  // it will give arithmetic exception because java can't be devide any number with 0  it means the value is infinite

		//caught exception it means it gives some suggestion to handle such type of exception
		//Thread.sleep(2000);
		
		try{
			int i = 8/0;
			
		}
		//catch(ArithmeticException e) { // instead of writing arithmetic exception better to use Throwable it will handle or catch any type of exception 
		//catch(Throwable e) {
		
		catch(Exception e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
			
		}
		
		System.out.println("handle");
	}

}
