/*Problem Statement:
Create a class named Counter containing an integer variable count initialized to $0$ and a synchronized method increment(). Read an integer $n$. Create two threads using the Runnable interface; each thread must call the increment() method $n$ times on the same shared Counter object.Execution & Output Requirements:
Start both threads, wait for both using join(), and print the final count in the main method in the exact format:Count = <final count> (which must equal $2 \times n$).*/

class Counter{
int count=0;
synchronized void increment(){
count++;
}
}

class MyRunnable implements Runnable{
int n=0;
MyRunnable(int num){
n=num;
}
int s=0;
Counter c=new Counter();
public void run(){
for(int i=0; i<n; i++){
c.increment();
}
s=c.count;
}
}

class M2{
public static void main(String[]args){
MyRunnable r1=new MyRunnable(5);
MyRunnable r2=new MyRunnable(5);
Thread t1=new Thread(r1);
Thread t2=new Thread(r2);
t1.start();
t2.start();
try{
t1.join();
t2.join();
}
catch(InterruptedException e){
System.out.println("Interrupted");
}
finally{
System.out.println("Final count = "+(r1.s+r2.s));
}
}
}