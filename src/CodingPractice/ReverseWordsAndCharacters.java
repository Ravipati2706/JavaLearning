package CodingPractice;

public class ReverseWordsAndCharacters {

	public static void main(String[] args) {

		String str = "I LOVE INDIA";
		String[] words = str.split("");
		for (int i = words.length - 1; i >= 0; i--) {
			for (int j = words[i].length() - 1; j >= 0; j--) {
				System.out.print(words[i].charAt(j));
			}
			
			System.out.print("");
		}

	}

}
