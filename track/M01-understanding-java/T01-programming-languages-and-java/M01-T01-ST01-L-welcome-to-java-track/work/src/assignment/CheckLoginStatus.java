package assignment;

public class CheckLoginStatus {
    public static void main(String[] args) {
        boolean isLoggedIn = true;
        String status = isLoggedIn ? "Logged in" : "Logged out";
        System.out.println("User is " + status);
    }
}
