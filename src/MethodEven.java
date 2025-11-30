import java.util.Scanner;

public class MethodEven {
    public static void EvenNOdd(){
     Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num =sc.nextInt();

        if(num %2==0){
            System.out.println(num+" is even number");
        }else {
            System.out.println(num+" is odd number");
        }
    }
    public static void  main(String[] args){
        EvenNOdd();


    }
}
