package com.andy.springdemo.entity.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "user")
public class UserDto implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    @Serial
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
