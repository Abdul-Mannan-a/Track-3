package com.zeta;
import java.util.concurrent.Executors;
class Worker2 implements Runnable {
    public void run(){
        System.out.println("Worker");
    }

}


public class ExecutionServiceDemo {
    public static void main(String args[]){
        ExecutionServiceDemo executor=Executors.newSingleThreadExecutor();
        executor.submit(new Worker2);

    }
}



