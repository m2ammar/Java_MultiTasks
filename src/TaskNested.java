

public class TaskNested{
public static void main(String[] args){
    int num;

    for(int i=1; i<=5; i++){
        for(int j=1; j<=10; j++){
            int multiplication = i*j;
            System.out.println(i + " x "+ j +" = "+ multiplication);

        }
        System.out.println();
    }
    }
}
