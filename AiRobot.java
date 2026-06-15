import java.util.*;
public class AiRobot {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int testCases = Integer.parseInt(input.nextLine());
		
		for (int qwerty = 0; qwerty < testCases; qwerty++) {
			String[] data = input.nextLine().split(" ");
			char[] directions = data[3].toCharArray();
			for (char element : directions) {
				if (element == 'R') {
					if (data[2].equals("N")) {
						data[2] = "E";
					} else if (data[2].equals("E")) {
						data[2] = "S";
					} else if (data[2].equals("S")) {
						data[2] = "W";
					} else if (data[2].equals("W")) {
						data[2] = "N";
					}
				} else if (element == 'L') {
					if (data[2].equals("N")) {
						data[2] = "W";
					} else if (data[2].equals("E")) {
						data[2] = "N";
					} else if (data[2].equals("S")) {
						data[2] = "E";
					} else if (data[2].equals("W")) {
						data[2] = "S";
					}
				} else {
					if (data[2].equals("N")) {
						data[1] = "" + (Integer.parseInt(data[1]) + 1);
					} else if (data[2].equals("E")) {
						data[0] = "" + (Integer.parseInt(data[0]) + 1);
					} else if (data[2].equals("S")) {
						data[1] = "" + (Integer.parseInt(data[1]) - 1);
					} else if (data[2].equals("W")) {
						data[0] = "" + (Integer.parseInt(data[0]) - 1);
					}
				}
			}
			String str = "";
			for (int i = 0; i < data.length-1; i++) {
				str += data[i] + " ";
			}
			str = str.substring(0, str.length()-1);
			System.out.println(str);
		}
	}

}
