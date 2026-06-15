import java.util.*;
public class Factorial {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int testCases = Integer.parseInt(input.nextLine());
		for (int qwerty = 0; qwerty < testCases; qwerty++) {
			int number = Integer.parseInt(input.nextLine());
			long result = 1;
			for (int i = 1; i <= number; i++) {
				result *= i;
			}
			System.out.println(result);
		}
	}

}
