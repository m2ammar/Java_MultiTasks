import java.util.Scanner;

public class method {
    public static int sumNumbers(int num) {

        int sum = 0;
        for (int i = 0; i <= num; i++){
            sum +=i;
    }return sum;
}
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int number=sc.nextInt();

        System.out.println("Sum = "+sumNumbers(number));
    }
}
