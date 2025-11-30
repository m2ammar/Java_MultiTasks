import java.util.Scanner;

public class Grading1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of Students");
        int total=sc.nextInt();

        calculateGrades(total, sc);
    }
    public static void calculateGrades(int students, Scanner sc){
        int countAGrade=0;
        int  countBGrade=0;
        int  countCGrade=0;
        int countDGrade=0;
        int countFail=0;

        for(int n=1; n<=students; n++){
            System.out.println("Enter marks of "+n);
            int marks=sc.nextInt();

            if(marks>=90){
                countAGrade++;
                System.out.println("Grade A");
            }else if(marks >=80 && marks<=89){
                countBGrade++;
                System.out.println("Grade B");
            }else if(marks >=70 && marks<=79){
                countCGrade++;
                System.out.println("Grade C");
            }else if(marks >=60 && marks<=69) {
                countDGrade++;
                System.out.println("Grade D");
            }else {
                countFail++;
                System.out.println("Fail");
            }
        }System.out.println("\nGrade Summary:");
        System.out.println("A: " + countAGrade);
        System.out.println("B: " + countBGrade);
        System.out.println("C: " + countCGrade);
        System.out.println("D: " + countDGrade);
        System.out.println("F: " + countFail);
    }
}
