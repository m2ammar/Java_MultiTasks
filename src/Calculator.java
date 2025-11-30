import java.util.Scanner;

public class Calculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter numbers to perform calculation");
        int num1=sc.nextInt();
        int num2=sc.nextInt();

        System.out.println("What operation you wanna perform");
        sc.nextLine();
        String op=sc.nextLine();

        if(op.equals("+")){
            int sum=num1+num2;
            System.out.println("The sum of "+num1+" and "+num2+" is: "+sum);
        }else if(op.equals("-")){
            int subtract=num1-num2;
            System.out.println("The Subtraction of "+num1+" and "+num2+" is: "+subtract);
        }else if(op.equals("*")){
            int multi=num1*num2;
            System.out.println("The multiplication of "+num1+" and "+num2+" is: "+multi);
        }else if(op.equals("/")) {
            if (num2 == 0) {
                System.out.println("Error cannot divide by 0");
            }
            int divide = num1 / num2;

            System.out.println("The division of " + num1 + " and " + num2 + " is: " + divide);
        }
        sc.close();

    }
}
