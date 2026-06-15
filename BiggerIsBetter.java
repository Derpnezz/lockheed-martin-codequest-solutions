import java.util.*;

public class BiggerIsBetter {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int testCases = Integer.parseInt(input.nextLine());
		for (int qwerty = 0; qwerty < testCases; qwerty++) {
			String[] gurt = input.nextLine().split(" ");
			int[] nums = new int[gurt.length];
			for (int i = 0; i < nums.length; i++) {
				nums[i] = Integer.parseInt(gurt[i]);
			}
			int highest = Integer.MIN_VALUE;
			for (int element : nums) {
				highest = (element > highest) ? element : highest;
			}
			System.out.println(highest);
		}
	}

}
