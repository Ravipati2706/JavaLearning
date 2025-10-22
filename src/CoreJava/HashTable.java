package CoreJava;

import java.util.Hashtable;

public class HashTable {

	public static void main(String[] args) {
		
		Hashtable ht = new Hashtable();
		ht.put("A", "Test");//1 // In hashtale we have put values on the basis of keys we dont have any indxing here like Arraylist
		ht.put("B", "Automation");//2 // Arraylist we have indexes but in hashtable we have keys we have to provide Key and value
        ht.put("c", "Webdriver");//3
        System.out.println(ht.size()); 
        ht.put("1", "100");//4 //  here put is method
        ht.put(2, 300);//5
        ht.put("3", "Hello");//6
        System.out.println(ht.size()); // Total size of ashtable
        System.out.println(ht.get("3")); // get particular Key value
        System.out.println(ht.get("c"));
        System.out.println(ht.get(2));
        
        //ristricted hashtable
        
        Hashtable<Integer,Integer> ht1 = new Hashtable<Integer,Integer>();
        ht1.put(219, 500);
        ht1.put(2020, 5000);
       // ht1.put(5, "Ravi")// This is not allowed because above hash table we have restricted with Integer type so we can not give 
	                        // any other data type value

        Hashtable<Integer,String> ht2 = new Hashtable<Integer,String>();
        ht2.put(219, "CARONA");
        ht2.put(2020, "VAXIN");  // This is Integer String combination this is also allowed 
}


	}


