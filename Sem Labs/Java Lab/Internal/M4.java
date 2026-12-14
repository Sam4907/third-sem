/*Problem Statement:
Read an integer $n$. Implement a producer-consumer model using a shared object that holds one integer at a time.
The producer thread puts numbers from $1$ to $n$ sequentially into the shared object.
The consumer thread takes each number and accumulates it into a running sum.
Execution & Output Requirements:
Use synchronized methods with wait() and notify() to coordinate the producer and consumer so that every number is processed exactly once. After both threads finish (join()), print the final sum in the main method in the exact format:
Consumed sum = <sum>*/

import java.util.*;

class SharedData {
    int number;
    boolean available = false;
    int sum = 0;

    public synchronized void put(int n) throws InterruptedException {
        while (available) {
            wait();
        }
        number = n;
        available = true;
        notify();
    }

    public synchronized void consume(int totalCount) throws InterruptedException {
        for (int i = 1; i <= totalCount; i++) {
            while (!available) {
                wait();
            }
            sum += number;
            available = false;
            notify();
        }
    }
}

class Producer extends Thread {
    SharedData data;
    int n;

    Producer(SharedData data, int n) {
        this.data = data;
        this.n = n;
    }

    public void run() {
        try {
            for (int i = 1; i <= n; i++) {
                data.put(i);
            }
        } catch (InterruptedException e) {
            System.out.println("Producer interrupted");
        }
    }
}

class Consumer extends Thread {
    SharedData data;
    int n;

    Consumer(SharedData data, int n) {
        this.data = data;
        this.n = n;
    }

    public void run() {
        try {
            data.consume(n);
        } catch (InterruptedException e) {
            System.out.println("Consumer interrupted");
        }
    }
}

public class M4 {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        SharedData sd = new SharedData();
        Producer p = new Producer(sd, n);
        Consumer c = new Consumer(sd, n);

        p.start();
        c.start();

        p.join();
        c.join();

        System.out.println("Consumed sum = " + sd.sum);
        sc.close();
    }
}