package com.liqiang.basic;

/**
 * @ClassName Person
 * @Description
 * @Author liqiang
 * @Date 2025/8/8 11:30
 */
public class Person {

    private String name = "lq";
    private int age;
    private final double salary = 100;
    private final static double salary2 = 1001;
    private static double salary3 = 1002;
    private static String address;
    private final static String hobby = "Programming";
    private final String hobby2 = "Programming2";
    private static Object obj = new Object();

    public void say() {
        System.out.println("person say...");
    }

    public static int calc(int op1, int op2) {
        op1 = 3;
        int result = op1 + op2;
        Object obj = new Object();
        return result;
    }

    public static void main(String[] args) {
        calc(1, 2);
    }


    /**
     * liqiang@liqiangdeMacBook-Pro jvm-case % javac /Users/Java/project/JVM/jvm-case/src/main/java/com/liqiang/basic/Person.java
     * liqiang@liqiangdeMacBook-Pro jvm-case % javap -c  -v  /Users/Java/project/JVM/jvm-case/src/main/java/com/liqiang/basic/Person2.class   -> /Users/Java/project/JVM/jvm-case/src/main/java/com/liqiang/basic/Person2.txt
     */
}
