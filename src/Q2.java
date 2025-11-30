import java.util.Scanner;

public class Q2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of day before travel");
        int days=sc.nextInt();
        System.out.println("Enter your age");
        int age=sc.nextInt();
        double fee=900;

        if(days>=30){
            fee=fee-(fee*20/100);
            if(age<12 || age>60){
            fee=fee-(fee*15/100);
                System.out.println("Total after advanced booking(20%) and below or abv age(15%) discount is "+fee);
            }else {
                System.out.println("Total after advanced booking(20%) discount is "+fee);
            }
        }else if(age<12 || age>60){
            System.out.println("Total after age discount (15%) is " + fee);
        } else {
            System.out.println("Total amount is "+fee);
        }
    }
}
