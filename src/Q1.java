import java.util.Scanner;

public class Q1 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your vehicle type");
        String vehicle=sc.nextLine();

        System.out.println("How many hours you have parked the car");
        int hour=sc.nextInt();
        double fee=0;

        if(vehicle.equalsIgnoreCase("Car")){
            fee=50*hour;

        }else if(vehicle.equals("Bike")){
            fee=20*hour;

        }else if(vehicle.equals("Truck")) {
            fee = 100 * hour;
        } if(hour>5){
            fee =fee-(fee*10/100);
            System.out.println("Total amount after 10% discount "+fee+"rs");
        } else {
            System.out.println("the total amount is "+fee+"rs");
        }
    }
}
