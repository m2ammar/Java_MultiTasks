import java.util.Scanner;

public class ExamALU{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter numbers");
        int num1=sc.nextInt();
        int num2=sc.nextInt();

        int sum=num1+num2;
        int product=num1*num2;
        int differ=num1-num2;
        int remain=num1%num2;

        System.out.println("Sum is "+sum);
        System.out.println("Product is "+product);
        System.out.println("Difference is "+differ);
        System.out.println("Remainder is "+remain);

        sc.close();
    }
}