public class LargestMethod {
    public static void main(String[] args){
       int largest = returnLargest(5,6,7);
        System.out.println("Largest no. is: "+largest);

    }

    public static  int returnLargest(int a, int b, int c){
        if(a>b && a>c){
            return a;
        }else if(b>a && b>c){
            return b;
        }else {
            return c;
        }
    }
}
