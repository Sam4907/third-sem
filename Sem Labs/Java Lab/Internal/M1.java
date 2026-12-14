/*Read n. Create two threads by extending the Thread class:
the first thread adds the numbers 1 to n/2,
the second thread adds the numbers n/2 + 1 to n.
Start both threads, wait for both with join(), then main prints
Total = <sum of both parts>*/


class MyThread extends Thread{
int n;
int sum=0;
MyThread(int num){
n=num;
}
public void run(){
for(int i=0; i<=n/2; i++){
sum+=i;
}
}
}

class MyThread2 extends Thread{
int n;
int sum=0;
MyThread2(int num){
n=num;
}
public void run(){
for(int i=(n/2)+1; i<=n; i++){
sum+=i;
}
}
}

class M1{
public static void main(String[]args){
MyThread t1=new MyThread(5);
MyThread2 t2=new MyThread2(5);
t1.start();
t2.start();
try{
t1.join();
t2.join();
}
catch(InterruptedException e){
System.out.println("Interrupted!");
}
finally{
System.out.println("Total = "+(t1.sum+t2.sum));
}
}
}