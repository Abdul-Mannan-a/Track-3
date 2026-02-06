package com.zeta;
public class Main {
    public static void main(String args[]) throws InterruptedException{
        Counter counter=new Counter();
        Thread t1=new Worker1(counter);
        t1.start;
//        Worker worker1=new Worker("staffi");
//        worker1.start();
//        try{
//            worker1.wait(3000);
//        }catch(Exception e){
//          e.printStackTrace();
//
//        }
        System.out.println("1=" +counter.getValue());
        Thread t2=new Worker1(counter);
        System.out.println("2=" +counter.getValue());
        t2.start();
//        Worker worker2=new Worker("Staffi2222");
//        worker2.start();
        System.out.println("3=" +counter.getValue());
    }
}
