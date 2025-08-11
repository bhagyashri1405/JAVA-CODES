import java.util.*;
public class Std{
int roll;
String name;
int marks;
double mo_no;
public Std(){
roll = 121;
name = "Shree";
marks = 75;
mo_no = 1234567890;
System.out.println("Roll.No: "+roll+" Name "+name+" Marks: "+marks+" Mobile No"+mo_no);
}
public Std(int r){
roll=r;
System.out.println("Roll.No: "+r);
}

public static void main(String args[]){

Std s1 = new Std(12 , "shree", 123 ,1234567890);
Std s2 = new Std(18);
}
}