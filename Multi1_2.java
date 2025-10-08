public class Multi1_2 extends Thread{
public void run(){
for(int i = 0;i<3;i++)
System.out.println("Thread is Running");
}
public static void main(String args[]){
Multi1_2 m1 = new Multi1_2();
Multi1_2 m2 = new Multi1_2();
Multi1_2 m3 = new Multi1_2();

m1.start();
m2.start();
m3.start();
}
}
