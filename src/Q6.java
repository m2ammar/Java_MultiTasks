import java.util.Scanner;

public class Q6 {
    public static boolean isSuspiciousTransaction(double amount, String location, String userLocation) {

        if (amount > 50000 && !userLocation.equalsIgnoreCase(location)) {

            return true;
        }
        return false;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter amount");
        double amount = sc.nextDouble();
        sc.nextLine();

        System.out.println("Enter your location");
        String location = sc.nextLine();

        String userLocation = "Gulshan-e-Iqbal";

        boolean result = isSuspiciousTransaction(amount, location, userLocation);
        if (result) {
            System.out.println("ALERT: Possible Fraud");
        } else {
            System.out.println("Transaction seems normal");
        }

    }
}
