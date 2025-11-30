public class Task2 {
    public static void main(String[] args){

        for(int i=1; i<=3; i++){
            System.out.println(i+" floor");
            for(int j=1; j<=5; j++){
                if(j %2==0){
                    System.out.println("Occupied");
                    System.out.println("Unoccupied");
                }
            }
            System.out.println();
        }
    }
}
