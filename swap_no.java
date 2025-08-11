import java.util.Scanner;
public class swap_no{
public static void main(String args[])
{
int m , n, temp;
Scanner a = new Scanner(System.in);
System.out.println("Enter First no.");
m=a.nextInt();
System.out.println("Enter Second no.");
n=a.nextInt();
temp=m;
m=n;
n=temp;
System.out.println("After swapping");
System.out.println("First no is: "+m);
System.out.println("Second no is: "+n);
}
}

