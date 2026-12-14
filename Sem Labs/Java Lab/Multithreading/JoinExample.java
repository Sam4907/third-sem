class MyThread extends Thread{
private String threadName;

MyThread(String name){
threadName=name;
}

public void run(){
System.out.println(threadName+" is starting.");
try{
Thread.sleep(2000);
}catch(InterruptedException e){
System.out.println(threadName+" interrupted.");
}
System.out.println(threadName+" is finished.");
}
}

public class JoinExample{
public static void main(String[] args){
MyThread t1=new MyThread("Thread-1");
MyThread t2=new MyThread("Thread-2");
MyThread t3=new MyThread("Thread-3");

t1.start();
t2.start();
t3.start();

try{
System.out.println("Waiting for threads to finish.");
t1.join();
t2.join();
t3.join();
}catch(InterruptedException e){
System.out.println("Main thread interrupted.");
}

System.out.println("All threads have finished execution.");
}
}