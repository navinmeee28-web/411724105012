import java.util.*;
public class Sum{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int sum=navin(a,b,c);
        System.out.println("SUM:"+sum);
        sc.close();
    }
    public static int navin(int a,int b,int c){
        int s=a*b*c;
        return s;
    }
}