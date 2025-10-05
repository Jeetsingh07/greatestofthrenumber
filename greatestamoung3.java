 import java.util.Scanner;
 public class greatestamoung3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in );
        System.out.print("enter first number:");
        int first=sc.nextInt();
         System.out.print("enter first number:");
        int second=sc.nextInt();
         System.out.print("enter first number:");
        int third=sc.nextInt();
    
    if(first>=second && first>=third) System.out.println(first);
    else if (second>=first&&second>=third) System.out.println(second);
    else System.out.println(third);
}
 }
