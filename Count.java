import java.util.*;
class Count{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n= sc.nextInt();
    System.out.println("Enter a number to found:");
    int x =sc.nextInt();
   int count=0;
    while(n>0){
      int r = n%10;
      if (r==x){
        count++;
      }
      n=n/10;
    }
    System.out.println(count);
  }
}
    
    
      
