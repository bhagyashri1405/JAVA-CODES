import java.util.*;
public class Greno{
public static void main(String[] args){
Scanner ab = new Scanner(System.in);
System.out.println("Enter First No");
int a=ab.nextInt();
System.out.println("Enter second No");
int b=ab.nextInt();
System.out.println("Enter third No");
int c=ab.nextInt();

if(a>b && a>c){
System.out.println("greater" +a);
}
else if(b>a && b>c){
System.out.println("greater" + b);
}else{
System.out.println("greater is" + c);
}
}
}