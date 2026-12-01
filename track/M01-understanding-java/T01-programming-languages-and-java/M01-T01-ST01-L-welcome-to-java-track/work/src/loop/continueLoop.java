package loop;

public class continueLoop {
    public static void main(String[] args) {
        int n = 10;
        for (int i = 1; i <= n; i++) {
            if (i == 3) {
                continue;
            }
            System.out.println(i);
        }
    }
}
