package assignment;

public class ElectricityBill {
    public static void main(String[] args) {
        int unit = 250;
        int bill = (unit <= 100) ? (unit * 2)
                : (unit <= 200) ? ((100 * 2) + (unit - 100) * 3)
                : (unit <= 300) ? ((100 * 2) + (100 * 3) + (unit - 200) * 5)
                : ((100 * 2) + (100 * 3) + (100 * 5) + (unit - 300) * 7);
        String res = "Electricity bill: " + bill;
        System.out.println(res);
    }
}
