/*Problem Statement:
Read two integers a and b. Create two threads using the Runnable interface:

Thread 1 prints the multiplication table of a from 1 to 10 in the format: a x i = result

Thread 2 prints the multiplication table of b from 1 to 10 in the exact same format.

Execution & Output Requirements:
Start both threads, use join() so that the main thread waits for both to complete, and print the completion message at the very end:Both tables printed*/

class MyRunnable implements Runnable{
int n=0;
MyRunnable(int num){
n=num;
}
public void run(){
for(int i=1; i<=10; i++){
System.out.println(n+" x "+i+" = "+(n*i));
}
}
}

class M3{
public static void main(String[]args){
MyRunnable r1=new MyRunnable(5);
MyRunnable r2=new MyRunnable(3);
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
System.out.println("Tables printed");
}
}
}