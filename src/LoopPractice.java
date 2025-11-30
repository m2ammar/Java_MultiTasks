public class LoopPractice {
    public static void main(String[] args){
        int n=10;
        int first=0;
        int second=1;
        System.out.println(first+" ");
        System.out.println(second+" ");

        for(int i=2; i<n; i++){
            int num=first+second;
            System.out.println(num+" ");
            first=second;
            second=num;
        }
    }
}
