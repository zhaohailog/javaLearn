package com.daohe.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class Aop {
    @Pointcut("execution(* com.daohe.service.*Service.*(..))")
    private void pt(){}

    @Around("Aop.pt()")
    public void method(ProceedingJoinPoint joinPoint) throws Throwable {
        Signature signature = joinPoint.getSignature();
        String declaringTypeName = signature.getDeclaringTypeName(); // 类名
        String methodName = signature.getName(); // 方法名

        long start = System.currentTimeMillis();
        // 测试，数据库查询，一万次执行的效率
        for (int i = 0; i <10000 ; i++) {
            joinPoint.proceed();
        }
        long end = System.currentTimeMillis();
        System.out.println( declaringTypeName+"."+methodName+"一万次执行的时间：" + (end - start) + "ms");
    }
}
