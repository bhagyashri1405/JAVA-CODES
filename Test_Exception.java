import java.util.*;
public class Test_Exception{
public static void main(String args[]){
Scanner sc = new Scanner(System.in);
int a = sc.nextInt();
int b = sc.nextInt();
try{
int div = a/b;
System.out.println("Division is: "+div);
}
catch(Exception e){
System.out.println("You Cannot divide any NO by Zero: "+e);
}
int add = a+b;
System.out.println("Addition is: "+add);
int sub = a-b;
System.out.println("Substraction is: "+sub);
int mul = a*b;
System.out.println("Multiplication is: "+mul);
/*int modulo = a%b;
System.out.println("Remainder is: "+modulo); this also give us exception if we put ip as zero*/
}
}

