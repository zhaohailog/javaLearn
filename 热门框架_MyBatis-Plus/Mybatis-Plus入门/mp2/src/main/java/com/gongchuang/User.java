package com.gongchuang;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.Version;
import lombok.Data;

@Data
// 表名映射
@TableName("user")
public class User {
    private Integer id;
    private int age;
    private String name;
    private String sex;
    private String username;
    @TableField(value = "pwd",select = false) // value字段映射，selet = false 不参与查询，但是查询字段结果为null
    private String password;
    @TableField(exist = false) // 不参与数据库查询，null,只为本地的java使用
    private String phone;
    @TableLogic(value = "0",delval = "1") // 逻辑删除，0未删除，1删除  实际上表中未删除
    private Integer deleted;
    @Version  // 乐观锁标记，防止并发修改出现的问题（2000并发以下）
    private Integer version;
}
