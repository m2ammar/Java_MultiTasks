import java.util.Scanner;

public class methodIsEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num=sc.nextInt();

        boolean result=isEven(num);
        if(isEven(num)){
            System.out.println("Even");
        }else {
            System.out.println("Odd");
        }
    }

    public static boolean isEven(int num) {
        return num%2==0;

    }
}
