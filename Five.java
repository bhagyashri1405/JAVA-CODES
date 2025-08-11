import java.util.*;
public class Five{
public static void main(String[] args){
Scanner ab = new Scanner(System.in);

System.out.println("Enter a No.");
int n = ab.nextInt();
for(int i=5;i<=n;i+=5){
System.out.println(i);
}
}
}