package com.daohe.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Component
@Aspect
public class Aop {
    @Pointcut("execution(* com.daohe.dao.*Dao.*(..))")
    private void pt(){}

    /**
     * 通知中，参数、返回值、异常的获取
     * 参数：都可
     * 返回值：@Around @AfterReturn
     * 异常： @Around @AfterThrowing
     */
    @Before("pt()")
    public void before(JoinPoint joinPoint){
        // 通过 getArgs获取原方法的参数（数组）
        Object[] args = joinPoint.getArgs();
        System.out.println("我是增强：Before," + Arrays.toString(args));
    }
    // Around 返回值获取
    @Around(value = "pt()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        Object proceed = joinPoint.proceed();
        System.out.println(proceed);
        return proceed;

    }
    // Around 获取异常
    @Around(value = "pt()")
    public Object aroundThrowing(ProceedingJoinPoint joinPoint)  {
        Object proceed = null;
        try {
            proceed = joinPoint.proceed();
        } catch (Throwable e) {
            System.out.println("异常："+e);
            throw new RuntimeException(e);
        }

        return proceed;

    }
    // AfterReturning 返回值获取
    // 返回值要放在形参位置，且必须在JoinPoint后
    @AfterReturning(value = "pt()",returning = "result")
    public void afterReturning(ProceedingJoinPoint joinPoint,Object result){
        System.out.println(result);
    }
    // AfterThrowing 异常获取
    // 异常要放在形参位置，且必须在JoinPoint后
    @AfterThrowing(value = "pt()",throwing = "e")
    public void afterThrowing(ProceedingJoinPoint joinPoint,Throwable e){
        System.out.println(e.getMessage());
    }

}
