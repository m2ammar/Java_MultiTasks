import java.util.Scanner;

public class BillCalculation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your total unit to calculate the bill");
        int unit = sc.nextInt();
        int total=0;

        if(unit <=100){
             total=unit*10;
            System.out.println("The total bill is "+total);
        }else if(unit >=101 && unit <=200){
             total=unit*15;
            System.out.println("The total bill is "+total);
        }else if(unit >=201 && unit <=300) {
             total = unit * 20;
            System.out.println("The total bill is " + total);
        }else if(unit >300) {
             total = unit * 25;
            System.out.println("The total bill is " + total);
        }if (total>2000){
            total=total + (total*10/100);
        }
        System.out.println("final bill (after surcharge if any) is "+total+"Rs");
        sc.close();
    }
}
