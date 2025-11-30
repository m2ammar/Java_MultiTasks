import java.util.Scanner;

public class Q9 {
    public static double calculateDiscount(double price,boolean isMember, boolean isFestival ){
        if(isMember && isFestival){
            return price-(price*25/100);
        }else if(isMember && !isFestival){
            return price-(price*15/100);
        }else if (!isMember && isFestival){
            return price-(price*10/100);
        }return price;
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter price");
        double price=sc.nextDouble();

        System.out.println("are you a members (true/false)");
        boolean isMember=sc.nextBoolean();
        System.out.println("Enter if there is a festival");
        boolean isFestival=sc.nextBoolean();

        double result=calculateDiscount(price, isMember, isFestival);
        System.out.println(result);
    }
}
