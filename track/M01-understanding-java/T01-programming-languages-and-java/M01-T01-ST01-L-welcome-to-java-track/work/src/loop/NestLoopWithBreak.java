package loop;

public class NestLoopWithBreak {
	public static void main(String[] args) {
		// label tag
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (j == 5) {
					break;
				}
				System.out.println("i: " + i + " " + "j: " + j);
			}
			System.out.println();
		}

	}

}
