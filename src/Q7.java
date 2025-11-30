import java.util.Scanner;

public class Q7 {
    public static String checkEligibility(int salary, int age, int creditScore){
        if(salary>50000 && age>=25 && age<=60 && creditScore>600){
            return "Eligible";
        }else if(salary>30000 && creditScore>600){
            return "Partially Eligible";
        }return "Not Eligible";
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your Salary");
        int salary=sc.nextInt();

        System.out.println("Enter your age");
        int age=sc.nextInt();

        System.out.println("Enter Credit Score");
        int creditScore=sc.nextInt();
        String result=checkEligibility(salary, age, creditScore);

        System.out.println("THe result "+result);
    }
}
