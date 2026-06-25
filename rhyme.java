import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class rhyme
{
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		
		System.out.println("Please enter your First WORD: ");
		String word1 = scn.nextLine().toLowerCase();
		System.out.println("Please enter your Second WORD: ");
		String word2 = scn.nextLine().toLowerCase();
		
		String sub = word1.substring(Math.max(0, word1.length() - 2));
		Pattern pattern = Pattern.compile("[a-zA-z]{1,2}" + sub + "\\b");
		Matcher matcher = pattern.matcher(word2);
		
		if (matcher.matches()){
		    System.out.println(word1 + " Rhymes with " + word2);
		} else {
		    System.out.println("The words don't RHYME");
		}
		
	}
}


