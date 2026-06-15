import java.util.*;

public class CaeserCipher {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)){
            int testCases = Integer.parseInt(input.nextLine()); // Read as string and parse
            
            char[] alphabet = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 
                              'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
            
            for (int qwerty = 0; qwerty < testCases; qwerty++) {
                int shift = Integer.parseInt(input.nextLine()); // Read shift as separate line
                String phrase = input.nextLine(); // Read the actual phrase
                
                StringBuilder result = new StringBuilder();
                
                // Process each character in the phrase
                for (char c : phrase.toCharArray()) {
                    if (c == ' ') {
                        result.append(' '); // Preserve spaces
                    } else {
                        // Find the original position
                        int originalPos = -1;
                        for (int i = 0; i < alphabet.length; i++) {
                            if (c == alphabet[i]) {
                                originalPos = i;
                                break;
                            }
                        }
                        
                        if (originalPos != -1) {
                            // Calculate new position with shift
                            int newPos = (originalPos - shift + 26) % 26;
                            result.append(alphabet[newPos]);
                        }
                    }
                }
                
                System.out.println(result.toString());
            }
        }
    }
}