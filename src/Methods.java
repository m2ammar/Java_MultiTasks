public class Methods {
    public static void pythagoras(double base, double per){
        double hyp;
        hyp=Math.sqrt(Math.pow(base,2)+Math.pow(per,2));
        System.out.printf("Hyp = %.3f",hyp );
    }

    public static void main(String[] args) {
        double base;
        double per;
        base = 1;
        per = 1;
        pythagoras(base,per);

    }
}