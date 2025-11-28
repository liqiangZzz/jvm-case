package com.liqiang.loader;

import java.io.*;

/**
 * @ClassName MyClassLoader
 * @Description 自定义类加载器，用于从指定目录加载.class文件
 * @Author liqiang
 * @Date 2025/8/5 17:58
 */
public class MyClassLoader extends ClassLoader {

    // 类文件的根目录路径
    private String root;

    /**
     * 重写findClass方法，这是类加载器的核心方法
     * @param name 类的全限定名(如com.example.Test)
     * @return 加载后的Class对象
     * @throws ClassNotFoundException 如果类找不到
     */
    @Override
    protected Class<?> findClass(String name) throws ClassNotFoundException {
        // 1. 从文件系统读取类的字节码
        byte[] classData = loadClassData(name);

        // 2. 调用defineClass将字节数组转换为Class对象
        return defineClass(name, classData, 0, classData.length);

    }


    /**
     * 从文件系统加载类的字节码
     * @param className 类的全限定名
     * @return 类的字节码数据，如果加载失败返回null
     */
    private byte[] loadClassData(String className) {
        // 将包名转换为文件路径，例如com.example.Test -> com/example/Test.class
        String fileName = root + File.separatorChar + className.replace('.', File.separatorChar) + ".class";

        try (InputStream ins = new FileInputStream(fileName)){
            ByteArrayOutputStream baos = new ByteArrayOutputStream();

            int bufferSize = 1024;

            byte[] buffer = new byte[bufferSize];

            int length = 0;

            // 读取.class文件内容到字节数组输出流
            while ((length = ins.read(buffer)) != -1) {
                baos.write(buffer, 0, length);
            }
            return baos.toByteArray();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new byte[0];
    }

    public String getRoot() {
        return root;
    }

    public void setRoot(String root) {
        this.root = root;
    }

    public static void main(String[] args) {

        MyClassLoader classLoader = new MyClassLoader();

        classLoader.setRoot("/Users/Java/project/algorithm/primary/src/main/java");

        try {
            Class<?> testClass  = classLoader.loadClass("com.liqiang.Test");

            System.out.println(testClass);

            Object object = testClass.newInstance();

            System.out.println(object.getClass().getClassLoader());

        } catch (ClassNotFoundException e) {

            e.printStackTrace();

        } catch (InstantiationException e) {

            e.printStackTrace();

        } catch (IllegalAccessException e) {

            e.printStackTrace();

        }

    }

}
