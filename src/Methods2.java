import java.io.PrintStream;

public class Methods2 {
    public static DistFtIn ft2ftin(double ft){
        DistFtIn d= new DistFtIn();
        //type casting(assume or convert)
        d.feet =(int)ft;
        d.inch=(ft - d.feet)*12;
        return d;

    }
    public static void main(String[] args){
        //value jb wapis aye to store kr sky
        DistFtIn d= new DistFtIn();
        double ft=2.25;
        d = ft2ftin(ft);
        System.out.printf("% 2.f feet is %d ft %.2f inch", ft, d.feet, d.inch);

    }
}
