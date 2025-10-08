public class Multi2_1 implements Runnable{
public void run(){
for(int i=0;i<3;i++)
System.out.println("Thread " +Thread.currentThread().getName()+" is running");
}

public static void main(String args[]){
Multi2_1 m = new Multi2_1();
Thread t1 = new Thread(m,"IT");
Thread t2 = new Thread(m,"CS");
Thread t3 = new Thread(m,"EC");

t1.start();
t2.start();
t3.start();
}
}

