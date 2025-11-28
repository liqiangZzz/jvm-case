package com.liqiang.reference;

/**
 * @ClassName Finalize
 * @Description
 * @Author liqiang
 * @Date 2025/8/18 14:56
 */
public class Finalize {

    // 保存对象引用
    public static Finalize save_hook = null;

    public void isAlive() {
        System.out.println("我还活着");
    }

    @Override
    public void finalize() {
        System.out.println("finalize方法被执行");
        Finalize.save_hook = this;
    }

    public static void main(String[] args) throws InterruptedException {
        save_hook = new Finalize();
        // 对象第一次成功拯救自己
        save_hook = null;
        System.gc();
        //暂停0.5秒，等待finalize方法执行
        Thread.sleep(500);
        if(save_hook != null){
            save_hook.isAlive();
        }else {
            System.out.println("好了，现在我死了");
        }


        //对象第二次拯救自己
        save_hook = null;
        System.gc();
        //暂停0.5秒，等待finalize方法执行
        Thread.sleep(500);
        if(save_hook != null){
            save_hook.isAlive();
        }else {
            System.out.println("我终于死亡了");
        }

    }
}
