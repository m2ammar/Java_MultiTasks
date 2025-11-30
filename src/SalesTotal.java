import java.util.Scanner;

public class SalesTotal {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("how many product you bought");
        int product=sc.nextInt();
        int total=0;

        for(int i=1; i<=product; i++){
            System.out.println("Enter the price of "+i+" product");
            int price=sc.nextInt();
            total+=price;
        }if(total>2000){
            total=total-(total*10/100);
            System.out.println("The total with 10% discount is "+total);
        }else {
            System.out.println("The total is " + total);
        }
    }
}
