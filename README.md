# JVM Case Study 项目

本项目是一个关于 Java 虚拟机(JVM)核心概念和实践案例的演示程序集合，涵盖了 JVM 内存模型、垃圾回收、类加载机制、性能优化等多个方面的示例代码。

## 项目概述

该项目旨在通过实际代码示例帮助开发者深入理解 JVM 的工作原理，包括但不限于：
- JVM 内存结构分析
- 堆内存与非堆内存溢出演示
- 四种引用类型的实际应用
- 类加载机制详解
- 死锁问题演示
- JVM 性能优化技巧

## 技术栈

- Java 8
- Spring Boot 2.7.18
- Maven 项目管理工具

## 项目结构

```
src/main/java/com/liqiang/
├── basic/              # 基础概念示例
├── constantPool/       # 常量池相关示例
├── controller/         # Spring Boot 控制器，用于演示内存溢出
├── demo/               # 栈相关示例
├── domain/             # 实体类
├── loader/             # 自定义类加载器
├── optimize/           # JVM 优化相关示例
├── reference/          # 四种引用类型演示
├── stack/              # 栈和死锁示例
├── test/               # 测试相关示例
├── utils/              # 工具类
└── StartApplication.java  # Spring Boot 启动类
```

## 功能模块

### 1. 基础概念 (basic)
包含 Java 对象内存布局的基础示例。

### 2. 常量池 (constantPool)
演示字符串常量池的工作原理和内存可见性问题。

### 3. 内存溢出演示 (controller)
- [HeapController](src/main/java/com/liqiang/controller/HeapController.java): 堆内存溢出演示
- [NonHeapController](src/main/java/com/liqiang/controller/NonHeapController.java): 非堆内存(Metaspace)溢出演示
- [TLController](src/main/java/com/liqiang/controller/TLController.java): ThreadLocal 内存泄漏演示

### 4. 引用类型 (reference)
- [SoftReferenceDemo](src/main/java/com/liqiang/reference/SoftReferenceDemo.java): 软引用演示
- [WeakReferenceDemo](src/main/java/com/liqiang/reference/WeakReferenceDemo.java): 弱引用演示
- [PhantomReferenceDemo](src/main/java/com/liqiang/reference/PhantomReferenceDemo.java): 虚引用演示
- [Finalize](src/main/java/com/liqiang/reference/Finalize.java): finalize 方法演示

### 5. 类加载器 (loader)
- [MyClassLoader](src/main/java/com/liqiang/loader/MyClassLoader.java): 自定义类加载器实现

### 6. 栈和死锁 (stack)
- [DeadLockDemo](src/main/java/com/liqiang/stack/DeadLockDemo.java): 死锁问题演示

### 7. JVM 优化 (optimize)
- [Demo2](src/main/java/com/liqiang/optimize/Demo2.java): 对象逃逸分析示例

## 运行环境配置

JVM 参数配置示例：

1. 堆内存溢出测试：
   ```
   -Xms10M -Xmx10M
   ```

2. Metaspace 溢出测试：
   ```
   -XX:MetaspaceSize=50M -XX:MaxMetaspaceSize=50M
   ```

## 快速开始

1. 克隆项目到本地
2. 使用 IntelliJ IDEA 或 Eclipse 导入 Maven 项目
3. 执行 `mvn clean install` 编译项目
4. 运行 [StartApplication](src/main/java/com/liqiang/StartApplication.java) 启动 Spring Boot 应用
5. 访问相应的接口测试各种内存问题

## 注意事项

此项目仅用于学习和研究 JVM 特性，请勿在生产环境中直接使用。

## 许可证

本项目仅供学习交流使用。