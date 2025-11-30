public class NestedLan {
    public static void main(String[] args){

        //Question: draw this
        // 123
        //456
        //789


        //I want to write series of number from 1 to 9 in 3x3 grid(box)
        int sum=1;

        for(int i=1; i<=3; i++){ ///not standard. outer loop
            for(int j=1; j<=3; j++){ // inner loop
                System.out.print(sum + " ");
                sum++;
            }
            System.out.println();
        }

    }
}
