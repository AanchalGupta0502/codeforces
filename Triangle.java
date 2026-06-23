import java.util.*;
public class Triangle{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int t=scan.nextInt();
        for(int i=0;i<t;i++){
            int a=scan.nextInt();
            int b=scan.nextInt();
            int c=scan.nextInt();
            int d=scan.nextInt();
            int x=(int) (Math.random() * (b - a + 1)) + a;
            int y=(int) (Math.random() * (c - b + 1)) + c;
            int z=(int) (Math.random() * (d - c + 1)) + c;
            System.out.println(x+" "+y+" "+z);
        }
    }
}