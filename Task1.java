public class task1 extends Thread {
public void run() {
for(int i = 0; i<5; i++){
System.out.println("Task 1 - count: " + i);
}
}
}

/*class Task2 extends Thread {
public void run() {
for(int i=0;i<5;i++){
System.out.println("Task 2 - Count: " +i);
}
}
}*/
class Task1_2{
public static void main(String args[]){
Task1 T1 = new Task1();
//Task2 T2 = new Task2();

T1.start();
//T2.start();
}
}