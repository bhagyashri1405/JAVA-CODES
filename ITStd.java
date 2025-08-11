class Student{
int fee;
public void get()
System.out.println("Used get()");
}
public class ITStd extends Student
{
int iterafee=200;
public void Display(){
System.out.println("In Display of IT Students");
}
public static void main(String args[])
{
ITStd i = new ITStd();
i.fee=91000;
i.get();
i.Dislay;
System.out.println("IT Student fee is "+ fee);
System.out.println("IT Student ITERA Fee is "+iterafee);
}
}

