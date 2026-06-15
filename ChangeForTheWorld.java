import java.util.*;
public class ChangeForTheWorld {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int testCases = Integer.parseInt(input.nextLine());
		
		for (int i = 0; i < testCases; i++) {
			String skibidiToilet = input.nextLine();
			char[] data = skibidiToilet.toCharArray();
			String str = "";
			for (char element : data) {
				if (element != '$' && element != '.') {
					str += "" + element;
				}
			}
			int totr = Integer.parseInt(str);
			int q = 0;
			int d = 0;
			int n = 0;
			int p = 0;
			while (totr > 0) {
				if (totr >= 25) {
					totr -= 25;
					q++;
				} else if (totr >= 10) {
					totr -= 10;
					d++;
				} else if (totr >= 5) {
					totr -= 5;
					n++;
				} else {
					totr--;
					p++;
				}
			}
			System.out.println(skibidiToilet);
			System.out.println("Quarters=" + q);
			System.out.println("Dimes=" + d);
			System.out.println("Nickels=" + n);
			System.out.println("Pennies=" + p);
		}
	}

}
