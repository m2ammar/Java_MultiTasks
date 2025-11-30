import java.util.Scanner;

public class Q4 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter units");
        int unit=sc.nextInt();
        double fee=0;

        if(unit>=0 && unit <=100){
            fee=5*unit;
        }else if(unit>=101 && unit<=300){
            fee=7*unit;
        }else if(unit>300){
            fee=10*unit;
        }if(fee>2000){
            fee=fee+(fee*5/100);
            System.out.println("Total amount after 5% surcharges "+fee);
        }else{
            System.out.println("Total amount "+fee);
        }

    }
}
