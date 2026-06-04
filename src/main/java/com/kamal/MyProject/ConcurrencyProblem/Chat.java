package com.kamal.MyProject.ConcurrencyProblem;

class MyChat {
    boolean flag = false;
    public synchronized void Questions(String s){
        if(flag){
            try {
                wait(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println(s);
        flag = true;
        notify();
    }

    public synchronized void Answers(String s){
        if(!flag){
            try {
                wait(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println(s);
        flag = false;
        notify();
    }
}
class T1 implements Runnable {
    MyChat c;
    String s1[] = { "Hi", "How are you ?", "I am also doing fine!" };

    public T1(MyChat c) {
        this.c = c;
        new Thread(this,"Questions").start();
    }

    @Override
    public void run() {
        for (int i = 0; i < s1.length; i++) {
            c.Questions(s1[i]);
        }
    }
}

class T2 implements Runnable {
    MyChat c;
    String[] s2 = { "Hi", "I am good, what about you?", "Great!" };

    public T2(MyChat c) {
        this.c = c;
        new Thread(this,"Answer").start();
    }

    @Override
    public void run() {
        for (int i = 0; i < s2.length; i++) {
            c.Answers(s2[i]);
        }
    }
}

public class Chat{
    public static void main(String[] args) {
            MyChat c = new MyChat();
            new T1(c);
            new T2(c);
    }
}