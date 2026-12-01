package loop;

public class sumofLoop {
    public static void main(String[] args) {
        int sum = 0;
        int num = 5;
        for (int i = 1; i <= num; i++) {
            sum = sum + i;
        }
        System.out.println("Sum: " + sum);
    }
}
