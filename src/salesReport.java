public class salesReport {
    public static void main(String[] args) {
        char num='*';

        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 5; j++) {
                for (num = '*'; num <= '5'; num++) {
                    System.out.println("Region " + i + " has  achieved " + j + num);

                }

            }
            System.out.println();
        }
    }
}
