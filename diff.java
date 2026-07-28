import java.util.*;
class Solution{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int product=1;
        int sum=0;
        System.out.println("enter a number");
        int n= sc.nextInt();
        while(n>0){
            int digit=n%10;
            product*=digit;
            sum+=digit;
            n/=10;
        }
        int result=product-sum;
        System.out.println("your number");
        System.out.println(result);
    }
}