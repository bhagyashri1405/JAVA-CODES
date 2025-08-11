public class Std1
{
int roll;
String name;
int marks;
public Std1(int roll , String name, int marks)
{
this.roll = roll;
this.name = name;
this.marks=marks;
}
public void display()
{
System.out.println("Roll No: "+roll+" Name "+name+" Marks "+marks);
}
public static void main(String args[])
{
Std1 s = new Std1(101, "shree",86);
s.display();
}
}