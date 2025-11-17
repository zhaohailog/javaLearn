package com.daohe.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

/**
 * AOP(Aspect Oriented Programing) : 面相切面编程（OOP（Object Oriented Programming）：面相对象编程。强调的是编程思想，如对象，类，封装、继承、多态这类的内容）
 * 特点： 无侵入式的进行功能的增强（类似iOS的runtime 和 前端的混入）
 */
// 通知类
@Component // bean
@Aspect // aop
public class Aop {
    // 切入点表达式：
    // execution(返回值类型（* 所有类型） com.daohe.dao.BookDao.update(..[所有类型]))
    //  @Pointcut("execution(* com.daohe.*.*Dao.update())") 🌰
    // 查find*(..) 🌰
    @Pointcut("execution(void com.daohe.dao.BookDao.update())")
    private void pc(){ // 连接点

    }

    /**
     * 通知类型：
     * 前、后、环绕、有异常，后（不触发）、只有异常，后（触发）
     */

    // 前
    @Before("pc()") // 切面
    public void method(){ // 通知
        System.out.println(System.currentTimeMillis());
    }

    // --------- 剩下的通知类型解释
/*
    // 后
    @After("pc()")
    public void after(){
        System.out.println(System.currentTimeMillis());
    }

    // 环绕
    // 注意：形参的返回值。around的方式，通知方法一定加形参和返回值【固定】
    @Around("pc()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        Object result = joinPoint.proceed(); // 原有的）
        System.out.println(System.currentTimeMillis()); // 增强的
        return result;
    }
    // 只有在原来的抛出异常的时候走增强的代码，否则不执行增强通知。后置
    @AfterThrowing("pc()")
    public Object afterThrowing(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println(System.currentTimeMillis()); // 增强的
        Object result = joinPoint.proceed(); // 原有的
        return result;
    }
    // 只有在原来的不抛出异常的时候走增强的代码，否则不执行增强通知。后置
    @AfterReturning("pc()")
    public Object afterReturning(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println(System.currentTimeMillis()); // 增强的
        Object result = joinPoint.proceed(); // 原有的
        return result;
    }
*/


}

