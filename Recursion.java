import java.util.*;
public class Recursion {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=print1(1,n,1);
        System.out.println("FA="+sum);
        sc.close();
    }
    public static int print1(int i,int n,int sum){
        if(i>n){
            return sum;
        }
        sum=sum*i;
        return print1(i+1,n,sum);
    }
}