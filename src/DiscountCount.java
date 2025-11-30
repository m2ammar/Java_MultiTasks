import java.util.Scanner;

public class DiscountCount {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter total price of purchase");
        double amount=sc.nextDouble();

        if(amount<=1000){
            System.out.println("No discount on it "+amount);
        }else if(amount>1000 && amount<=5000){
             amount=amount -(amount*5/100);
            System.out.println("Bill with 5% discount "+amount);
        }else if(amount>5000 && amount<10000) {
            amount = amount - (amount * 10 / 100);
            System.out.println("Bill with 10% discount " + amount);
        }else if( amount>10000){
            amount = amount-(amount*15/100);
            System.out.println("Bill with 15% discount "+amount);
        }amount=amount+(amount *8/100);
        System.out.println("Final amount after 8% sales tax on discount items "+amount+" Rs");
        sc.close();
    }
}
