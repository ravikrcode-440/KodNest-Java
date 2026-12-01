package assignment;

public class CheckEmployeeeBonus {
    public static void main(String[] args) {
        int salary = 40000;
        int exp = 5;
        int bonus = (exp > 5) ? salary * 10 / 100 : 0;
        System.out.println(bonus);

    }
}