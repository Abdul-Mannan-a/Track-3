

package com.zeta;

public class Counter{
    int count=0;
    void increement() {
        System.out.println("Inside " + count);
        synchronized (this) {
            for (; ; ) {
                count++;
            }
        }
    }
    synchronized int getValue(){
        return count;

    }
}

public class Worker1 extends Thread {

    private Counter counter;
    public Worker1(Counter counter){
        this.counter=counter;
    }
//    public void run(){
//        synchronized (this) {
//        for(int i=0;i<5;i++){
//            System.out.println("Thread : "+Thread.currentThread());
//            try {
//                wait(3000);
//                Thread.sleep(1000);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }}
//            try{
//                System.out.println("Thread : "+Thread.currentThread());
//               // throw new RuntimeException();
//            }catch(InterruptedException e){
//                e.printStackTrace();
//            }
}


