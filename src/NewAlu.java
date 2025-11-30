import java.util.Scanner;

public class NewAlu {
        public static void main(String[] args){
            Scanner sc= new Scanner(System.in);
            System.out.println("Enter numbers");
            int num1=sc.nextInt();
            int num2=sc.nextInt();
            int num3=sc.nextInt();

            int sum=num1+num2+num3;
            int product=num1*num2*num3;
            double aver=(num1+num2+num3)/3.0;
            int max, mini;

            max=( num1 > num2 ? num1:num2 ) > num3 ? (num1>num2 ? num1: num2):num3;//it can be done in two steps
            mini=( num1 < num2 ? num1:num2 ) < num3 ? (num1<num2 ? num1: num2):num3;//it can be done in two steps

            System.out.println("Sum is "+sum);
            System.out.println("Product is "+product);
            System.out.println("Average is "+aver);
            System.out.println("max "+max);
            System.out.println("Minimum "+mini);

            sc.close();
        }

    }
