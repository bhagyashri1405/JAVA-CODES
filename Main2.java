class MyThread extends Thread{
public void run() {
System.out.println("Thread is running");
}
public void watch(){
System.out.println("Thread is watching");
}
}
public class Main2{
public static void main(String args[]){
MyThread t1 = new MyThread();
MyThread t2 = new MyThread();
t1.start();
t1.watch();
t2.start();
}
}