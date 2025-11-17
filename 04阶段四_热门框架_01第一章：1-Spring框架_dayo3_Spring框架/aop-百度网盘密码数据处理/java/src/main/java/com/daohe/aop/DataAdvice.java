package com.daohe.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class DataAdvice {
    @Pointcut("execution(* com.daohe.service.*Service.*(..))")
    private void pt(){}

    @Around("pt()")
    public Object dealPasswordData(ProceedingJoinPoint joinPoint)  {
        System.out.println("啊哈哈哈哈哈");
        // 获取原始方法的参数数据
        Object[] args = joinPoint.getArgs();
        // 遍历获取到对应的密码，进行处理
        for (int i = 0; i < args.length; i++) {
            // 是否是String
            if (args[i] instanceof String){
                // 去掉空格
                args[i] = ((String) args[i]).trim();
            }
        }
        // 改完后，再放回
        Object proceed = null;
        try {
            proceed = joinPoint.proceed(args);
        } catch (Throwable e) {
            System.out.println("异常了？？");
            throw new RuntimeException(e);
        }
        System.out.println(args);
        return proceed;
    }
}
