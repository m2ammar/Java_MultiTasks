import java.util.Scanner;

public class UpNLow {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your name");
        String name=sc.nextLine();
        System.out.println("Enter your Score");
        int score=sc.nextInt();

        if(score>=90){
            System.out.println("Excellent "+name.toUpperCase());
        }else if(score>=70) {
            System.out.println("Good "+name);
        }else {
            System.out.println("Needs Improvement "+name.toLowerCase());
        }
        sc.close();
    }
}
