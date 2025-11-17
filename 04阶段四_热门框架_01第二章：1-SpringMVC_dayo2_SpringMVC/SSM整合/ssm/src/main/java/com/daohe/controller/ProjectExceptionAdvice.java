package com.daohe.controller;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// 异常处理器
@RestControllerAdvice
public class ProjectExceptionAdvice {

    // 系统异常
    @ExceptionHandler(SystemException.class)
    public Result doSystemException(SystemException exception){
        // 记录日志（留下记录，找到责任人）
        // 通知运维（让运维恢复）
        // 发送邮件到具体负责的开发者（让开发者修复）
        return new Result(exception.getCode(),null, exception.getMessage());
    }
    // 业务异常
    @ExceptionHandler(BusinessException.class)
    public Result doSystemException(BusinessException exception){
        return new Result(exception.getCode(),null, exception.getMessage());
    }

    // 未知异常
    @ExceptionHandler(Exception.class)
    public Result doException(Exception exception){
        System.out.println("啊哈哈，异常我捕捉到你了");
        return new Result(Code.UNKNOWN_ERROR,null,"系统异常，请稍后再试");
    }
}
