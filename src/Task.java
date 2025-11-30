import java.util.Scanner;

public class Task {
    public static void main(String[] args){
        Scanner sc = new Scanner(System .in);

        System.out.println("Enter your gender");
        int gender =sc.nextInt();

        System.out.println("Enter your age");
        int age=sc.nextInt();

        if(age <=50){
            int Male=0;
            int Female=0;
            if (gender == Male){
                System.out.println("Section A");
            }else if (gender == Female){
                System.out.println("Section B");
            }
        }else if(age>50){
            System.out.println("Section c");
        }
    }
}
