import java.util.Scanner;

    public class Q10 {

        public static int calculateFine(int speed, int speedLimit, boolean isSchoolZone) {
            int fine = 0;

            int excess = speed - speedLimit;

            if(excess <= 0) {
                fine = 0;
            } else if(excess <= 20) {
                fine = 200;
            } else if(excess <= 40) {
                fine = 500;
            } else {
                fine = 1000;
            }

            // Double the fine if it’s a school zone
            if(isSchoolZone && fine > 0) {
                fine *= 2;
            }

            return fine;
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Enter speed (km/h):");
            int speed = sc.nextInt();

            System.out.println("Enter speed limit (km/h):");
            int speedLimit = sc.nextInt();

            System.out.println("Is it a school zone? (true/false):");
            boolean isSchoolZone = sc.nextBoolean();

            int fine = calculateFine(speed, speedLimit, isSchoolZone);
            System.out.println("Total Fine: ₹" + fine);
       }
}
