package com.kamal.MyProject.ConcurrencyProblem;

public class TestThread{
    public static void main(String[] args) {
        MyRunnable obj = new MyRunnable("Thread=A");
        obj.start();

        MyRunnable obj2 = new MyRunnable("Thread=B");
        obj2.start();

        MyExtendable obj3 = new MyExtendable("Thread=X");
        obj3.startThread();
    }

}

class MyExtendable extends Thread{
    private Thread t;
    private String threadName;


    public MyExtendable(String threadName) {
        this.threadName = threadName;
    }

    public void run(){
        try {
            for(int i = 0; i < 10; i++){
                System.out.println(threadName +i+ " is running via Extendable");
                Thread.sleep(100);
            }
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }

    public void stopThread(){
        t.interrupt();
    }

    public  void startThread(){
       if(t == null){
           t = new Thread(this);
           t.start();
       }
    }
}

class MyRunnable implements Runnable{
    private Thread t;
    private String threadName;
    public MyRunnable(String threadName){
        this.threadName = threadName;
    }
    @Override
    public void run() {
        System.out.println("In to MyRunnableDemo");
        try {
        for(int i=0;i<10;i++){
                System.out.println("Thread "+threadName+i+" is running");
                Thread.sleep(100);

        }} catch (InterruptedException e) {
            System.out.println("Thread Interrupted");
        }

    }

    public void start(){
            if(t==null){
                t = new Thread(this,threadName);
                t.start();
            }
    }

}