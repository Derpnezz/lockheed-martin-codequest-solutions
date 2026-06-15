import java.util.Scanner;

public class AreYouASpy {
   public static void main(String[] args) {
	   Scanner input = new Scanner(System.in); // open scanner
	   int testCases = Integer.parseInt(input.nextLine()); // read first line for how many test cases
          
       for (int qwerty = 0; qwerty < testCases; qwerty++) { // for each test case: (uses qwerty variable name to not interfere with for loop naming conventions)
    	      String[] data = input.nextLine().toLowerCase().split("\\|");
    	      char[] sentMessageChars = data[0].replaceAll("[^a-zA-Z ]", "").toCharArray();
    	      char[] receivedMessageChars = data[1].replaceAll("[^a-zA-Z ]", "").toCharArray();
    	      boolean check = true;
    	      for (int i = 0; i < receivedMessageChars.length; i++) {
    	    	     boolean charExists = false;
    	    	     for (int y = 0; y < sentMessageChars.length; y++) {
    	    	    	    if (receivedMessageChars[i] == sentMessageChars[y]) charExists = true;
    	    	     }
    	    	     if (!charExists) {
    	    	    	    check = false;
    	    	     }
    	      }
    	      if (check) System.out.println("That's my secret contact!");
    	      else System.out.println("You're not a secret agent!");
       }
   }
}
