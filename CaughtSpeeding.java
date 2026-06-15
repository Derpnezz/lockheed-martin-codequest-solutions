import java.util.*;
public class CaughtSpeeding {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int testCases = Integer.parseInt(input.nextLine());
		for (int qwerty = 0; qwerty < testCases; qwerty++) {
			String[] data = input.nextLine().split(" ");
			int speed = Integer.parseInt(data[0]);
			if (data[1].equals("true")) speed-=5;
			if (speed <= 60) {
				System.out.println("no ticket");
			} else if (speed <= 80) {
				System.out.println("small ticket");
			} else {
				System.out.println("big ticket");
			}
		}
	}

}
