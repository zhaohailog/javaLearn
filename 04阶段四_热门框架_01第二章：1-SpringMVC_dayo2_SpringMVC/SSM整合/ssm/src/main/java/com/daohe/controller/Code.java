package com.daohe.controller;
// 返回前端数据的状态码code
public class Code {
    // 返回数据状态码 =============================================
    // 200 成功 0失败 1成功
    // 增加 成功
    public static final Integer SAVE_SUCCESS = 20011;
    // 删除 成功
    public static final Integer DELETE_SUCCESS = 20021;
    // 修改 成功
    public static final Integer UPDATE_SUCCESS = 20031;
    // 查询 成功
    public static final Integer SELECT_SUCCESS = 20041;

    // 增加 失败
    public static final Integer SAVE_ERROR = 20010;
    // 删除 失败
    public static final Integer DELETE_ERROR = 20020;
    // 修改 失败
    public static final Integer UPDATE_ERROR = 20030;
    // 查询 失败
    public static final Integer SELECT_ERROR = 20040;



    // 异常状态码 =============================================
    // 系统异常
    public static final Integer SYSTEM_ERROR = 50099;
    // 业务异常
    public static final Integer BUSINESS_ERROR = 69999;
    // 未知异常
    public static final Integer UNKNOWN_ERROR = 79999;

    // 超时异常...
    // .....

}
