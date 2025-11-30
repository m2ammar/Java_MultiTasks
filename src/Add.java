import java.util.Scanner;

public class Add {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter numbers");
        int num=sc.nextInt();
        int sum=0;

        while(num>0){
            int num1=num%10;
            sum +=num1;
            num=num/10;
        }
        System.out.println(sum);
    }
}
