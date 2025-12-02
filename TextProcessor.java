import java.util.Scanner;

public class TextProcessor {
    public static int countWords(String text) {
        String[] words = text.trim().split("\\s+");
        return words.length;
    }
	
    public static String toUpperCase(String text) {
        return text.toUpperCase();
    }
	
    public static String toLowerCase(String text) {
        return text.toLowerCase();
    }
	
    public static int countCharacters(String text) {
        return text.length();
    }
	
    public static String replaceSpacesWithUnderscores(String text) {
        return text.replace(" ", "_");
    }

	public static boolean isPalindrome(String text) {
		String cleanText = text.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
		String reversed = new StringBuilder(cleanText).reverse().toString();
		return cleanText.equals(reversed);
	}
	
	public static String reverseText(String text) {
		return new StringBuilder(text).reverse().toString();
	}
	
	public static int countSentences(String text) {
		if (text.trim().isEmpty()) return 0;
		String[] sentences = text.split("[.!?]+");
		return sentences.length;
	}

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Input Your Text Using Latin Symbols:");
        String inputText = scanner.nextLine();
		
		int choice;
		do {
			System.out.println("\nChoose the Task:");
			System.out.println("1/Count Words");
			System.out.println("2/Convert Text to Upper Register");
			System.out.println("3/Convert Text to Lower Register");
			System.out.println("4/Count Symbols");
			System.out.println("5/Replace Spaces with Underscores");
			System.out.println("6/Check if Text is Palindrome");
			System.out.println("7/Reverse Text");
			System.out.println("8/Count Sentences");
			System.out.println("0/Exit\n");
			
			choice = scanner.nextInt();
			scanner.nextLine();

			switch (choice) {
				case 1:
					System.out.println("Words Count: " + countWords(inputText));
					break;
				case 2:
					System.out.println("Converted to Upper Register: " + toUpperCase(inputText));
					break;
				case 3:
					System.out.println("Converted to Lower Register: " + toLowerCase(inputText));
					break;
				case 4:
					System.out.println("Symbols Count: " + countCharacters(inputText));
					break;
				case 5:
					System.out.println("Spaces Replaces with Underscores: " + replaceSpacesWithUnderscores(inputText));
					break;
				case 6:
					boolean palindrome = isPalindrome(inputText);
					System.out.println("Is Palindrome: " + palindrome);
					break;
				case 7:
					System.out.println("Reversed Text: " + reverseText(inputText));
					break;
				case 8:
					System.out.println("Sentences Found: " + countSentences(inputText));
					break;
                case 0:
                    System.out.println("Exiting the Program.");
                    break;
				default:
					System.out.println("Incorrect Input. Please, Input a Number From 0 To 8.");
					break;
			}
		} while (choice != 0);
        scanner.close();
    }
}
