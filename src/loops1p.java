import java.util.Scanner;

public class loops1p {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num;
        int sum=0;

        do{
            System.out.println("Enter a number");
            num=sc.nextInt();
            System.out.println(num);
            sum +=num;
        }while(num !=0);
        System.out.println(sum);
    }
}
