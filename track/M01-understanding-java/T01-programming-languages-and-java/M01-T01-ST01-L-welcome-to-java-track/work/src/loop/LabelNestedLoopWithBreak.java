package loop;

public class LabelNestedLoopWithBreak {
	public static void main(String[] args) {
		// label tag
		outer: for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (i == 3) {
					break outer;
				}
				System.out.println("i: " + i + " " + "j: " + j);
			}
			System.out.println();
		}

	}

}
