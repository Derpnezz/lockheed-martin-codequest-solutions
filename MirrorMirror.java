import java.util.*;
public class MirrorMirror {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int testCases = Integer.parseInt(input.nextLine());
		for (int qwertyuiop = 0; qwertyuiop < testCases; qwertyuiop++) {
			char[] arr = input.nextLine().toCharArray();
			String str = "";
			for (int i = arr.length-1; i >= 0; i--) {
				str += arr[i];
			}
			System.out.println(str);
		}
	}

}
