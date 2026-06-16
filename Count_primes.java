import java.util.*;
public class Count_primes{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        for(int i=1;i<=n;i++){
            if(i<=1){
                //System.out.println(i+"Not Prime");
                continue;
            }
            else if(i!=2 && i%2==0){
                //System.out.println(i+"Not prime");
                continue;
            }
            else if(i==2){
                System.out.println(i);
                count++;
            }
            else{
                boolean check=true;
                for(int j=3;j<i;j+=2){
                    if(i%j==0){
                        check=false;
                        break;
                    }
                }
                if(check){
                    System.out.println(i);
                    count++;
                }
                else{
                    //System.out.println(i+" is not prime");
                    continue;
                }
            }
        }
        System.out.println("COUNT:"+count);
        sc.close();
    }
}