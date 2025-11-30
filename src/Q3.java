import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter severity level");
        int sever = sc.nextInt();

        System.out.println("Enter your age");
        int age = sc.nextInt();

        if (age > 65 && sever >= 3) {
            System.out.println("High Priority");
        }else if (sever >= 4) {
                System.out.println("Critical");
            } else if (sever >= 2 && sever <= 3) {
                System.out.println("Moderate");
            } else if (sever == 1) {
                System.out.println("Low");
            }


    }
}
