import java.util.Scanner;

public class Q5 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your marks");
        double marks=sc.nextDouble();

        System.out.println("You have any extracurricular activities <y/n>");
        char ans=sc.next().toLowerCase().charAt(0);

        if(marks>=90){
            System.out.println("Congratulation you got direct admission ");
        }else if(marks>=75 && marks<=89){
            if(ans=='y'){
                System.out.println("Conditional Admission");
            }else {
                System.out.println("Rejected");
            }
        }else if(marks<75){
            System.out.println("Rejected");
        }
        sc.close();
    }
}
