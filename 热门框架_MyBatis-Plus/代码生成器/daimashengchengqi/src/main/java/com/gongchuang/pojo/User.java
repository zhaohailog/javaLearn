package com.gongchuang.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author 赵海龙
 * @since 2025-08-06
 */
@Getter
@Setter
@ToString
@TableName("user")
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @TableField("age")
    private Integer age;

    @TableField("name")
    private String name;

    @TableField("sex")
    private String sex;

    @TableField("username")
    private String username;

    @TableField("pwd")
    private String pwd;

    /**
     * 逻辑删除标记
     */
    @TableLogic(value = "0",delval = "1")
    private Boolean deleted;

    /**
     * 乐观锁标记
     */
    @Version
    private Integer version;
}
