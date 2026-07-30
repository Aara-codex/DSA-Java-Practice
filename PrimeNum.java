import java.util.*;
public class PrimeNum{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        while(true){
            System.out.println("enter a number:");
            int n=sc.nextInt();
            if(n==0){
                break;
            }
            boolean ans=isprime(n);
        System.out.println(ans);


        }
        sc.close();
       
        
    }
    static boolean isprime(int n){
        if(n<=1){
            return false;
        }
        int c=2;
        while(c*c<=n){
            if(n%c==0){
                return false;
            }
            c++;
        } return c*c>n;
        


    }
}