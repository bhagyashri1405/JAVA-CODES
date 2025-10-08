public class Multi2_2 implements Runnable{
public void run(){

System.out.println("Thread is running");
}

public static void main(String args[]){
Multi2_2 m = new Multi2_2();
Thread t1 = new Thread(m);
Thread t2 = new Thread(m);
Thread t3 = new Thread(m);

t1.start();
t2.start();
t3.start();
}
}

