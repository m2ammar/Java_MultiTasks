import java.util.Scanner;

public class Grading {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter How many numbers of students there ");
        int students=sc.nextInt();

        countFailPass(students, sc);
    }
    public static void countFailPass(int  Students, Scanner sc){
        int countPass=0;
        int countFail=0;

        for(int i=1; i<=Students; i++){
            System.out.println("Enter the marks of student "+i );
            int marks=sc.nextInt();
            if(marks >=50){
                countPass++;
            }else {
                countFail++;
            }
        }
        System.out.println("Passed: "+countPass);
        System.out.println("Failed: "+countFail);
    }
}
