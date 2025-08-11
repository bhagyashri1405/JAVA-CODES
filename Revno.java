import java.util.*;
public class Revno{
public static void main(String args[]){

Scanner ab = new Scanner(System.in);
System.out.println("Enter a no");
int n = ab.nextInt();
for(int i=1;i<=n;i++){
System.out.println(i);
}

System.out.println("Reversed No Are");
for(int i=n;i>0;i--){
System.out.println(i);
}


}
}