package com.gongchuang;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.ToString;

@Data
// getter/setter  有参/无参构造  toString    Equals   HashTo
@TableName("ssm_book")

public class MyBook {
    private Integer id;
    private String name;
    private String type;
    private String desription;
}
