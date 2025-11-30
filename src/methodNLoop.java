import java.util.Scanner;

public class methodNLoop {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number");
        int numbers=sc.nextInt();

        countEvenOdd(numbers);
    }
    public static void countEvenOdd(int num){
        int evenCount=0;
        int oddCount=0;

        for(int i=1; i<=num; i++){
            if(i %2==0){
                evenCount++;
            }else {
                oddCount++;
            }
        }System.out.println("Even Numbers "+evenCount);
        System.out.println("Odd Numbers "+oddCount);
    }
}
