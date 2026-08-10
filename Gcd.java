import java.util.*;
public class Gcd {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int x=a;
        int y=b;
        // int gcd=1;
        // for(int i=1;i<=Math.min(a,b);i++){
        //     if(a%i==0 && b%i==0){
        //         gcd=Math.max(gcd,i);
        //     }
        // }
        // System.out.println("GCD:"+gcd);
        
        while(b!=0){
            int temp=a%b;
            a=b;
            b=temp;
        }
        System.out.println("GCD:"+a);
        int lcm;
        lcm=(x*y)/a;
        System.out.println("LCM:"+lcm);
        sc.close();
    }
}