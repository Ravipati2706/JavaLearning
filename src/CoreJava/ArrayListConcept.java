package CoreJava;

import java.util.ArrayList;

public class ArrayListConcept {

	public static void main(String[] args) {

		// 1.Arraylist is dynamic nature
		// 2.We can create duplcate values or elements
		// 3. it maintain insertion order
		// 4.Synchronized
		// 5.It allows the random access we can fetch the value on the basis of indexes
		// 6.We can store generic and non generic values in ArrayList

		ArrayList ar = new ArrayList();
		ar.add(100);// 0 // here add is the method
		ar.add(200);// 1
		ar.add(300);// 2
		System.out.println(ar.size());

		ar.add(500);// 3
		ar.add(600);// 4
		ar.add(700);// 5
		System.out.println(ar.size());

		ar.add("selenium");// 6
		ar.add(12.33);// 7
		ar.add('R');// 8
		ar.add(900);// 9
		System.out.println(ar.size());
		ar.remove(9);
		System.out.println(ar.size());

		System.out.println(ar.get(6));
		// System.out.println(ar.get(9));// it gives IndexOutOfBoundException because
		// there is no 9th index value

		// To print all the values of arraylist using forloop
		for (int i = 0; i < ar.size(); i++) {
			System.out.println(ar.get(i));
		}

		// restring Arraylist means we can add only one type of values under bellow
		// ArrayList object
		ArrayList<Integer> ar1 = new ArrayList<Integer>();
		ar1.add(10000);
		ar1.add(50000);
		// ar1.add("QAT");// it i not possible becaue we restricted this arraylist as
		// Integer type so we can not add String values

		ArrayList<String> ar2 = new ArrayList<String>();
		ar2.add("QA");
		ar2.add("DEV");
		// ar2.add(789);// it i not possible becaue we restricted this arraylist as
		// String type so we can not add Integer values
	}

}
