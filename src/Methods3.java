public class Methods3 {
    public static boolean isPrime(int a){
        for(int i=2; i<a;i++ ){
            if (a%i==0){
                return false;
            }
        }
        return true;

    }
}
