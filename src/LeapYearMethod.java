import java.util.Scanner;

public class LeapYearMethod {
    public static void checkLeapYear(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an year to check if the year is leap year or not");
        int year=sc.nextInt();

        if((year %4==0 && year % 100 !=0) ||  (year % 400==0)){
            System.out.println("The year "+year+" is leap year");
        }else {
                System.out.println("The year "+year+" is not a leap year");

        }
    }
    public static void main(String[] args){

        checkLeapYear();
    }
}
