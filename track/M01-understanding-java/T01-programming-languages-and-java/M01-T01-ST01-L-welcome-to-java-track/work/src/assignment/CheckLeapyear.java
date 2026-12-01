package assignment;

public class CheckLeapyear {
    public static void main(String[] args) {
        int year = 2024;
        String res = (year % 4 == 0) ? "Leap year" : "Not a Leap year";
        System.out.println(res);
    }
}
