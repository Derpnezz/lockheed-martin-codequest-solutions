import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class AEIOU {
   public static void main(String[] args) {
	   Scanner input = new Scanner(System.in);
		int testCases = Integer.parseInt(input.nextLine());
          
           for (int qwerty = 0; qwerty < testCases; qwerty++) { // for each test case: (uses qwerty variable name to not interfere with for loop naming conventions)
              char[] data = input.nextLine().toLowerCase().toCharArray();
              int count = 0;
              for (int i = 0; i < data.length; i++) {
            	  	if (data[i] == 'a' || data[i] == 'e' || data[i] == 'i' || data[i] == 'o' || data[i] == 'u') count++;
              }
              System.out.println(count);
           }
   }
}
