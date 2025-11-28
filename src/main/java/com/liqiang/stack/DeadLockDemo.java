package com.liqiang.stack;

/**
 * @ClassName DeadLockDemo
 * @Description
 * @Author liqiang
 * @Date 2025/9/4 16:41
 */
public class DeadLockDemo {

    public static void main(String[] args) {
        DeadLock deadLock1 = new DeadLock(true);
        DeadLock deadLock2 = new DeadLock(false);
        new Thread(deadLock1).start();
        new Thread(deadLock2).start();
    }
}


class MyLock{

    public static Object obj1 = new Object();
    public static Object obj2 = new Object();
}

class DeadLock implements Runnable{

    private  boolean flag;

    DeadLock(boolean flag){
        this.flag = flag;
    }
    @Override
    public void run() {
        if(flag){
            while ( true){
                synchronized (MyLock.obj1){
                    System.out.println(Thread.currentThread().getName() + "----if获得obj1锁");
                    synchronized (MyLock.obj2) {
                        System.out.println(Thread.currentThread().getName() + "----if获得obj2锁");
                    }
                }
            }
        }else {
            while ( true){
                synchronized (MyLock.obj2){
                    System.out.println(Thread.currentThread().getName() + "----else获得obj2锁");
                    synchronized (MyLock.obj1) {
                        System.out.println(Thread.currentThread().getName() + "----else获得obj1锁");
                    }
                }
            }
        }
    }
}
