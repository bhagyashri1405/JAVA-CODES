import java.util.*;
public class Grenoco{
public static void main(String args[]){
Scanner ab = new Scanner(System.in);
System.out.println("Enter First No");
int a=ab.nextInt();
System.out.println("Enter second No");
int b=ab.nextInt();
System.out.println("Enter Third No");
int c=ab.nextInt();



//int max = (a>b) ? a:b;
//System.out.println("Great no is" + max);

int great = (a > b) ? ((a > c) ? a : c) : ((b > c) ? b : c);
System.out.println("Great no is" + great);

}
}