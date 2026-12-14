class Buffer{
    int data;
    boolean available=false;
    synchronized void produce(int value){
        while(available){
            try{
                wait();
            }
            catch(InterruptedException e){
                System.out.println("Process interrupted");
            }
        }
        data=value;
        available=true;
        System.out.println("Produced");
        notify();
    }
    synchronized void consume(){
        while(!available){
            try{
                wait();
            }
            catch(InterruptedException e){
                System.out.println("Process interrupted");
            }
        }
        available=false;
        System.out.println("Consumed");
        notify();
    }
}

public class Task{
    public static void main(String[] args){
        Buffer b=new Buffer();
        Thread t1=new Thread(()->{for(int i=0; i<5; i++){
            b.produce(i);
        }});
        Thread t2=new Thread(()->{for(int i=0; i<5; i++){
            b.consume();
        }});
        t1.start();
        t2.start();
    }
}