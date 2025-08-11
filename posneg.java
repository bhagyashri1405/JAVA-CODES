import java.util.Scanner;
public class posneg{
public static void main(String args[]){
int a;
Scanner c = new Scanner(System.in);
System.out.print("Enter No.");
a=c.nextInt();
if(a==0){
System.out.print("Num Is zero");
}else if(a>0){
System.out.print("Num is Positive");
}else{
System.out.print("Num Is Negative");
}
}
}