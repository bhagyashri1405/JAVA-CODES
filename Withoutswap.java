import java.util.*;
public class Withoutswap{
public static void main(String [] args){
          int a, b;
          Scanner s= new Scanner(System.in);
          System.out.println("Enter first number:");
          a=s.nextInt();
          System.out.println("Enter second number:");
          b=s.nextInt();
          a=a+b;
          b=a-b;
          a=a-b;
          System.out.println("First number:"+a);
          System.out.println("Second number:"+b);
}
}