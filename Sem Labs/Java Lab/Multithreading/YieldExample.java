public class YieldExample{
public static void main(String[] args){
Thread producer=new Thread(new ProducerTask(),"Producer");
Thread consumer=new Thread(new ConsumerTask(),"Consumer");
producer.start();
consumer.start();
}
}

class ProducerTask implements Runnable{
@Override
public void run(){
for(int i=0;i<5;i++){
System.out.println(Thread.currentThread().getName()+": Producing item "+i);
Thread.yield();
}
}
}

class ConsumerTask implements Runnable{
@Override
public void run(){
for(int i=0;i<5;i++){
System.out.println(Thread.currentThread().getName()+": Consuming item "+i);
}
}
}