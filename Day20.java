import java.util.Scanner;

public class Day20 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();//200
        int y=sc.nextInt();//100

        int sp=6;
        int jp=5;
        double total1=x* 0.5 *sp;
        double total2=y*0.4*jp;

        double total=total1+total2;

        System.out.printf("%.2f",total);


    }
    
}

/* s=200=>100*6=600
    j=100=>40*5=200
    sp=6
    jp=5
s+j=800

*/